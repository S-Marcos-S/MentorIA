// MentorIA account service: email/password, Google ID tokens, sessions and
// per-item progress sync. Passwords are never stored or logged in plain text.
const ACCESS_TTL = 15 * 60;
const REFRESH_TTL = 60 * 24 * 60 * 60;
const PBKDF2_ITERATIONS = 100000;
const enc = new TextEncoder();
const dec = new TextDecoder();

function b64url(bytes) {
  let s = "";
  for (const b of new Uint8Array(bytes)) s += String.fromCharCode(b);
  return btoa(s).replaceAll("+", "-").replaceAll("/", "_").replaceAll("=", "");
}
function b64urlDecode(str) {
  str = str.replaceAll("-", "+").replaceAll("_", "/");
  while (str.length % 4) str += "=";
  const bin = atob(str);
  return Uint8Array.from(bin, (c) => c.charCodeAt(0));
}
async function sha256(str) {
  return b64url(await crypto.subtle.digest("SHA-256", enc.encode(str)));
}
function randomToken() {
  return b64url(crypto.getRandomValues(new Uint8Array(32)));
}
function timingSafeEqual(a, b) {
  if (a.length !== b.length) return false;
  let diff = 0;
  for (let i = 0; i < a.length; i++) diff |= a.charCodeAt(i) ^ b.charCodeAt(i);
  return diff === 0;
}
async function pbkdf2(password, saltB64, iterations) {
  const key = await crypto.subtle.importKey("raw", enc.encode(password), "PBKDF2", false, ["deriveBits"]);
  const bits = await crypto.subtle.deriveBits(
    { name: "PBKDF2", hash: "SHA-256", salt: b64urlDecode(saltB64), iterations }, key, 256);
  return b64url(bits);
}
async function hmac(secret, data) {
  const key = await crypto.subtle.importKey("raw", enc.encode(secret),
    { name: "HMAC", hash: "SHA-256" }, false, ["sign", "verify"]);
  return b64url(await crypto.subtle.sign("HMAC", key, enc.encode(data)));
}
async function issueAccess(env, user) {
  const now = Math.floor(Date.now() / 1000);
  const payload = b64url(enc.encode(JSON.stringify(
    { sub: user.id, email: user.email, iat: now, exp: now + ACCESS_TTL })));
  return `${payload}.${await hmac(env.AUTH_SECRET, payload)}`;
}
async function verifyAccess(env, request) {
  const auth = request.headers.get("authorization") || "";
  if (!auth.startsWith("Bearer ")) return null;
  const [payload, sig] = auth.slice(7).split(".");
  if (!payload || !sig) return null;
  if (!timingSafeEqual(sig, await hmac(env.AUTH_SECRET, payload))) return null;
  try {
    const data = JSON.parse(dec.decode(b64urlDecode(payload)));
    if (!data.sub || data.exp < Math.floor(Date.now() / 1000)) return null;
    return data;
  } catch { return null; }
}
function json(body, status = 200) {
  return new Response(JSON.stringify(body), {
    status,
    headers: {
      "content-type": "application/json; charset=utf-8",
      "cache-control": "no-store",
      "x-content-type-options": "nosniff",
      "referrer-policy": "no-referrer",
    },
  });
}
const fail = (status, error) => json({ error }, status);
function validEmail(email) {
  return typeof email === "string" && email.length <= 254 &&
    /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email);
}
async function body(request) {
  try { return await request.json(); } catch { return {}; }
}
async function createSession(env, user, familyId) {
  const refresh = randomToken();
  const now = Math.floor(Date.now() / 1000);
  await env.DB.prepare(
    "INSERT INTO sessions (id,user_id,refresh_hash,family_id,expires_at,revoked,created_at) VALUES (?,?,?,?,?,0,?)")
    .bind(crypto.randomUUID(), user.id, await sha256(refresh),
      familyId || crypto.randomUUID(), now + REFRESH_TTL, now).run();
  return { accessToken: await issueAccess(env, user), refreshToken: refresh,
    user: { id: user.id, email: user.email, name: user.name || "" } };
}
// Rate limit: 5 failures per account+IP in 15 minutes, then a growing lockout.
async function rateCheck(env, key) {
  const row = await env.DB.prepare("SELECT * FROM login_attempts WHERE key=?").bind(key).first();
  const now = Math.floor(Date.now() / 1000);
  if (row && row.locked_until > now) return row.locked_until - now;
  return 0;
}
async function rateFail(env, key) {
  const now = Math.floor(Date.now() / 1000);
  const row = await env.DB.prepare("SELECT * FROM login_attempts WHERE key=?").bind(key).first();
  if (!row || now - row.window_start > 900) {
    await env.DB.prepare(
      "INSERT OR REPLACE INTO login_attempts (key,count,window_start,locked_until) VALUES (?,1,?,0)")
      .bind(key, now).run();
    return;
  }
  const count = row.count + 1;
  const lock = count >= 5 ? now + Math.min(3600, 60 * 2 ** (count - 5)) : 0;
  await env.DB.prepare("UPDATE login_attempts SET count=?,locked_until=? WHERE key=?")
    .bind(count, lock, key).run();
}
async function rateClear(env, key) {
  await env.DB.prepare("DELETE FROM login_attempts WHERE key=?").bind(key).run();
}
function clientIp(request) {
  return request.headers.get("cf-connecting-ip") || "unknown";
}

async function register(env, request) {
  const { name, email, password } = await body(request);
  const mail = String(email || "").trim().toLowerCase();
  if (!validEmail(mail)) return fail(400, "invalid_email");
  if (typeof password !== "string" || password.length < 8 || password.length > 200)
    return fail(400, "weak_password");
  const existing = await env.DB.prepare("SELECT id FROM users WHERE email=?").bind(mail).first();
  if (existing) return fail(409, "email_in_use");
  const salt = b64url(crypto.getRandomValues(new Uint8Array(16)));
  const user = { id: crypto.randomUUID(), email: mail,
    name: String(name || "").trim().slice(0, 80) };
  await env.DB.prepare(
    "INSERT INTO users (id,email,name,password_hash,salt,iterations,google_sub,created_at) VALUES (?,?,?,?,?,?,NULL,?)")
    .bind(user.id, mail, user.name, await pbkdf2(password, salt, PBKDF2_ITERATIONS),
      salt, PBKDF2_ITERATIONS, Math.floor(Date.now() / 1000)).run();
  return json(await createSession(env, user), 201);
}

async function login(env, request) {
  const { email, password } = await body(request);
  const mail = String(email || "").trim().toLowerCase();
  const key = await sha256(`${clientIp(request)}:${mail}`);
  const wait = await rateCheck(env, key);
  if (wait) return json({ error: "rate_limited", retryAfterSeconds: wait }, 429);
  const user = validEmail(mail)
    ? await env.DB.prepare("SELECT * FROM users WHERE email=?").bind(mail).first() : null;
  // Run the same hashing work whether or not the account exists.
  const salt = user?.salt || b64url(new Uint8Array(16));
  const hash = await pbkdf2(String(password || ""), salt, user?.iterations || PBKDF2_ITERATIONS);
  if (!user || !user.password_hash || !timingSafeEqual(hash, user.password_hash)) {
    await rateFail(env, key);
    return fail(401, "invalid_credentials");
  }
  await rateClear(env, key);
  return json(await createSession(env, user));
}

let jwksCache = null;
async function googleLogin(env, request) {
  if (!env.GOOGLE_CLIENT_ID) return fail(503, "google_not_configured");
  const { idToken } = await body(request);
  const parts = String(idToken || "").split(".");
  if (parts.length !== 3) return fail(401, "invalid_google_token");
  let header, payload;
  try {
    header = JSON.parse(dec.decode(b64urlDecode(parts[0])));
    payload = JSON.parse(dec.decode(b64urlDecode(parts[1])));
  } catch { return fail(401, "invalid_google_token"); }
  const now = Math.floor(Date.now() / 1000);
  if (header.alg !== "RS256" ||
      !["accounts.google.com", "https://accounts.google.com"].includes(payload.iss) ||
      payload.aud !== env.GOOGLE_CLIENT_ID || payload.exp < now || !payload.sub ||
      !validEmail(payload.email || "") || payload.email_verified !== true)
    return fail(401, "invalid_google_token");
  if (!jwksCache || jwksCache.exp < now) {
    const res = await fetch("https://www.googleapis.com/oauth2/v3/certs");
    if (!res.ok) return fail(503, "google_keys_unavailable");
    jwksCache = { keys: (await res.json()).keys, exp: now + 3600 };
  }
  const jwk = jwksCache.keys.find((k) => k.kid === header.kid);
  if (!jwk) return fail(401, "invalid_google_token");
  const key = await crypto.subtle.importKey("jwk", jwk,
    { name: "RSASSA-PKCS1-v1_5", hash: "SHA-256" }, false, ["verify"]);
  const ok = await crypto.subtle.verify("RSASSA-PKCS1-v1_5", key,
    b64urlDecode(parts[2]), enc.encode(`${parts[0]}.${parts[1]}`));
  if (!ok) return fail(401, "invalid_google_token");
  const mail = payload.email.toLowerCase();
  let user = await env.DB.prepare("SELECT * FROM users WHERE google_sub=?")
    .bind(payload.sub).first();
  if (!user) {
    user = await env.DB.prepare("SELECT * FROM users WHERE email=?").bind(mail).first();
    if (user) {
      await env.DB.prepare("UPDATE users SET google_sub=? WHERE id=?")
        .bind(payload.sub, user.id).run();
    } else {
      user = { id: crypto.randomUUID(), email: mail,
        name: String(payload.name || "").slice(0, 80) };
      await env.DB.prepare(
        "INSERT INTO users (id,email,name,password_hash,salt,iterations,google_sub,created_at) VALUES (?,?,?,NULL,NULL,NULL,?,?)")
        .bind(user.id, mail, user.name, payload.sub, now).run();
    }
  }
  return json(await createSession(env, user));
}

async function refresh(env, request) {
  const { refreshToken } = await body(request);
  if (!refreshToken) return fail(401, "invalid_refresh");
  const hash = await sha256(String(refreshToken));
  const session = await env.DB.prepare("SELECT * FROM sessions WHERE refresh_hash=?")
    .bind(hash).first();
  const now = Math.floor(Date.now() / 1000);
  if (!session) return fail(401, "invalid_refresh");
  if (session.revoked) {
    // Reuse of a rotated token: revoke the whole family.
    await env.DB.prepare("UPDATE sessions SET revoked=1 WHERE family_id=?")
      .bind(session.family_id).run();
    return fail(401, "refresh_reuse_detected");
  }
  if (session.expires_at < now) return fail(401, "refresh_expired");
  await env.DB.prepare("UPDATE sessions SET revoked=1 WHERE id=?").bind(session.id).run();
  const user = await env.DB.prepare("SELECT * FROM users WHERE id=?")
    .bind(session.user_id).first();
  if (!user) return fail(401, "invalid_refresh");
  return json(await createSession(env, user, session.family_id));
}

async function logout(env, request) {
  const { refreshToken } = await body(request);
  if (refreshToken) {
    await env.DB.prepare("UPDATE sessions SET revoked=1 WHERE refresh_hash=?")
      .bind(await sha256(String(refreshToken))).run();
  }
  return json({ ok: true });
}

async function syncProgress(env, request, auth) {
  const data = await body(request);
  const items = Array.isArray(data.items) ? data.items.slice(0, 2000) : [];
  for (const item of items) {
    if (!item || typeof item.key !== "string" || item.key.length > 200 ||
        typeof item.updatedAt !== "number") continue;
    const value = JSON.stringify(item.value ?? null);
    if (value.length > 200000) continue;
    const existing = await env.DB.prepare(
      "SELECT updated_at FROM progress_items WHERE user_id=? AND item_key=?")
      .bind(auth.sub, item.key).first();
    if (!existing) {
      await env.DB.prepare(
        "INSERT INTO progress_items (user_id,item_key,value_json,updated_at) VALUES (?,?,?,?)")
        .bind(auth.sub, item.key, value, item.updatedAt).run();
    } else if (item.updatedAt > existing.updated_at) {
      await env.DB.prepare(
        "UPDATE progress_items SET value_json=?,updated_at=? WHERE user_id=? AND item_key=?")
        .bind(value, item.updatedAt, auth.sub, item.key).run();
    }
  }
  const rows = await env.DB.prepare(
    "SELECT item_key,value_json,updated_at FROM progress_items WHERE user_id=?")
    .bind(auth.sub).all();
  return json({ items: rows.results.map((r) => ({
    key: r.item_key, value: JSON.parse(r.value_json), updatedAt: r.updated_at })) });
}

async function deleteUser(env, userId) {
  await env.DB.prepare("DELETE FROM progress_items WHERE user_id=?").bind(userId).run();
  await env.DB.prepare("DELETE FROM sessions WHERE user_id=?").bind(userId).run();
  await env.DB.prepare("DELETE FROM password_resets WHERE user_id=?").bind(userId).run();
  await env.DB.prepare("DELETE FROM users WHERE id=?").bind(userId).run();
}

async function resetRequest(env, request) {
  const { email } = await body(request);
  const mail = String(email || "").trim().toLowerCase();
  // Always answer the same way so accounts cannot be enumerated.
  if (validEmail(mail)) {
    const user = await env.DB.prepare("SELECT * FROM users WHERE email=?").bind(mail).first();
    if (user && user.password_hash) {
      const token = randomToken();
      await env.DB.prepare(
        "INSERT INTO password_resets (token_hash,user_id,expires_at,used) VALUES (?,?,?,0)")
        .bind(await sha256(token), user.id, Math.floor(Date.now() / 1000) + 3600).run();
      if (env.RESEND_API_KEY && env.EMAIL_FROM) {
        await fetch("https://api.resend.com/emails", {
          method: "POST",
          headers: { authorization: `Bearer ${env.RESEND_API_KEY}`,
            "content-type": "application/json" },
          body: JSON.stringify({ from: env.EMAIL_FROM, to: mail,
            subject: "MentorIA — redefinir senha",
            text: `Use este código para redefinir sua senha (vale 1 hora): ${token}` }),
        }).catch(() => {});
      }
    }
  }
  return json({ ok: true });
}

async function resetConfirm(env, request) {
  const { token, password } = await body(request);
  if (typeof password !== "string" || password.length < 8) return fail(400, "weak_password");
  const row = await env.DB.prepare("SELECT * FROM password_resets WHERE token_hash=?")
    .bind(await sha256(String(token || ""))).first();
  if (!row || row.used || row.expires_at < Math.floor(Date.now() / 1000))
    return fail(400, "invalid_reset_token");
  const salt = b64url(crypto.getRandomValues(new Uint8Array(16)));
  await env.DB.prepare("UPDATE users SET password_hash=?,salt=?,iterations=? WHERE id=?")
    .bind(await pbkdf2(password, salt, PBKDF2_ITERATIONS), salt,
      PBKDF2_ITERATIONS, row.user_id).run();
  await env.DB.prepare("UPDATE password_resets SET used=1 WHERE token_hash=?")
    .bind(row.token_hash).run();
  await env.DB.prepare("UPDATE sessions SET revoked=1 WHERE user_id=?")
    .bind(row.user_id).run();
  return json({ ok: true });
}

const deletePage = `<!doctype html><html lang="pt-BR"><head><meta charset="utf-8">
<meta name="viewport" content="width=device-width,initial-scale=1">
<title>MentorIA — excluir conta</title>
<style>body{background:#000;color:#fff;font-family:system-ui;margin:0;display:grid;place-items:center;min-height:100vh}
main{max-width:380px;padding:24px;width:100%;box-sizing:border-box}h1{font-size:24px}
p{color:#b8c0cc;line-height:1.5}input,button{width:100%;padding:14px;margin:8px 0;border-radius:12px;
border:1px solid #333;background:#111;color:#fff;box-sizing:border-box;font-size:16px}
button{background:#b3261e;border:0;font-weight:600}#msg{min-height:24px}</style></head>
<body><main><h1>Excluir conta do MentorIA</h1>
<p>Isso apaga sua conta, sessões e todo o progresso sincronizado. Não dá para desfazer.</p>
<input id="email" type="email" placeholder="E-mail" autocomplete="email">
<input id="password" type="password" placeholder="Senha" autocomplete="current-password">
<button id="go">Excluir minha conta</button><p id="msg"></p></main>
<script>document.getElementById('go').onclick=async()=>{const m=document.getElementById('msg');
m.textContent='Excluindo...';const r=await fetch('/v1/account/delete-web',{method:'POST',
headers:{'content-type':'application/json'},body:JSON.stringify({
email:document.getElementById('email').value,
password:document.getElementById('password').value})});
m.textContent=r.ok?'Conta excluída.':'E-mail ou senha incorretos.';};</script>
</body></html>`;

async function deleteWeb(env, request) {
  const { email, password } = await body(request);
  const mail = String(email || "").trim().toLowerCase();
  const key = await sha256(`${clientIp(request)}:delete:${mail}`);
  if (await rateCheck(env, key)) return fail(429, "rate_limited");
  const user = validEmail(mail)
    ? await env.DB.prepare("SELECT * FROM users WHERE email=?").bind(mail).first() : null;
  const salt = user?.salt || b64url(new Uint8Array(16));
  const hash = await pbkdf2(String(password || ""), salt, user?.iterations || PBKDF2_ITERATIONS);
  if (!user || !user.password_hash || !timingSafeEqual(hash, user.password_hash)) {
    await rateFail(env, key);
    return fail(401, "invalid_credentials");
  }
  await deleteUser(env, user.id);
  return json({ ok: true });
}

export default {
  async fetch(request, env) {
    const url = new URL(request.url);
    const path = url.pathname;
    try {
      if (request.method === "GET" && path === "/health") return json({ ok: true });
      if (request.method === "GET" && path === "/delete-account") {
        return new Response(deletePage, { headers: {
          "content-type": "text/html; charset=utf-8", "cache-control": "no-store",
          "x-content-type-options": "nosniff",
          "content-security-policy": "default-src 'none'; style-src 'unsafe-inline'; script-src 'unsafe-inline'; connect-src 'self'" } });
      }
      if (request.method === "POST" && path === "/v1/auth/register") return register(env, request);
      if (request.method === "POST" && path === "/v1/auth/login") return login(env, request);
      if (request.method === "POST" && path === "/v1/auth/google") return googleLogin(env, request);
      if (request.method === "POST" && path === "/v1/auth/refresh") return refresh(env, request);
      if (request.method === "POST" && path === "/v1/auth/logout") return logout(env, request);
      if (request.method === "POST" && path === "/v1/auth/reset-request") return resetRequest(env, request);
      if (request.method === "POST" && path === "/v1/auth/reset-confirm") return resetConfirm(env, request);
      if (request.method === "POST" && path === "/v1/account/delete-web") return deleteWeb(env, request);
      if (path === "/v1/progress/sync" || path === "/v1/account") {
        const auth = await verifyAccess(env, request);
        if (!auth) return fail(401, "unauthorized");
        if (request.method === "POST" && path === "/v1/progress/sync")
          return syncProgress(env, request, auth);
        if (request.method === "DELETE" && path === "/v1/account") {
          await deleteUser(env, auth.sub);
          return json({ ok: true });
        }
      }
      return fail(404, "not_found");
    } catch {
      return fail(500, "internal_error");
    }
  },
};
