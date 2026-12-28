import { test } from "node:test";
import assert from "node:assert/strict";
import { DatabaseSync } from "node:sqlite";
import { readFileSync } from "node:fs";
import worker from "../src/index.js";

function makeEnv() {
  const db = new DatabaseSync(":memory:");
  db.exec(readFileSync(new URL("../schema.sql", import.meta.url), "utf8"));
  const DB = {
    prepare(sql) {
      return {
        args: [],
        bind(...args) { this.args = args; return this; },
        async first() { return db.prepare(sql).get(...this.args) || null; },
        async all() { return { results: db.prepare(sql).all(...this.args) }; },
        async run() { db.prepare(sql).run(...this.args); return { success: true }; },
      };
    },
  };
  return { DB, AUTH_SECRET: "test-secret-only", _db: db };
}
async function call(env, path, { method = "POST", body, token } = {}) {
  const res = await worker.fetch(new Request(`https://auth.test${path}`, {
    method,
    headers: { "content-type": "application/json",
      ...(token ? { authorization: `Bearer ${token}` } : {}) },
    body: body ? JSON.stringify(body) : undefined,
  }), env);
  return { status: res.status, data: await res.json().catch(() => ({})) };
}

test("register, login right and wrong, no plain password stored", async () => {
  const env = makeEnv();
  const reg = await call(env, "/v1/auth/register",
    { body: { name: "Ana", email: "ana@example.com", password: "senha-forte-1" } });
  assert.equal(reg.status, 201);
  assert.ok(reg.data.accessToken && reg.data.refreshToken);
  const row = env._db.prepare("SELECT * FROM users").get();
  assert.notEqual(row.password_hash, "senha-forte-1");
  assert.ok(row.salt && row.iterations === 100000);
  const bad = await call(env, "/v1/auth/login",
    { body: { email: "ana@example.com", password: "errada-123" } });
  assert.equal(bad.status, 401);
  const good = await call(env, "/v1/auth/login",
    { body: { email: "ana@example.com", password: "senha-forte-1" } });
  assert.equal(good.status, 200);
});

test("rate limit locks after repeated failures", async () => {
  const env = makeEnv();
  await call(env, "/v1/auth/register",
    { body: { email: "b@example.com", password: "senha-forte-1" } });
  let last;
  for (let i = 0; i < 6; i++) {
    last = await call(env, "/v1/auth/login",
      { body: { email: "b@example.com", password: "errada-123" } });
  }
  assert.equal(last.status, 429);
});

test("refresh rotates and reuse revokes the family", async () => {
  const env = makeEnv();
  const reg = await call(env, "/v1/auth/register",
    { body: { email: "c@example.com", password: "senha-forte-1" } });
  const rotated = await call(env, "/v1/auth/refresh",
    { body: { refreshToken: reg.data.refreshToken } });
  assert.equal(rotated.status, 200);
  assert.notEqual(rotated.data.refreshToken, reg.data.refreshToken);
  const reuse = await call(env, "/v1/auth/refresh",
    { body: { refreshToken: reg.data.refreshToken } });
  assert.equal(reuse.status, 401);
  const after = await call(env, "/v1/auth/refresh",
    { body: { refreshToken: rotated.data.refreshToken } });
  assert.equal(after.status, 401);
});

test("progress sync merges per item and users cannot see each other", async () => {
  const env = makeEnv();
  const a = await call(env, "/v1/auth/register",
    { body: { email: "a@example.com", password: "senha-forte-1" } });
  const b = await call(env, "/v1/auth/register",
    { body: { email: "d@example.com", password: "senha-forte-1" } });
  await call(env, "/v1/progress/sync", { token: a.data.accessToken,
    body: { items: [{ key: "lesson:1", value: { done: true }, updatedAt: 200 }] } });
  const older = await call(env, "/v1/progress/sync", { token: a.data.accessToken,
    body: { items: [{ key: "lesson:1", value: { done: false }, updatedAt: 100 }] } });
  assert.equal(older.data.items[0].value.done, true);
  const other = await call(env, "/v1/progress/sync",
    { token: b.data.accessToken, body: { items: [] } });
  assert.equal(other.data.items.length, 0);
  const anon = await call(env, "/v1/progress/sync", { body: { items: [] } });
  assert.equal(anon.status, 401);
});

test("expired/tampered access token is rejected", async () => {
  const env = makeEnv();
  const reg = await call(env, "/v1/auth/register",
    { body: { email: "e@example.com", password: "senha-forte-1" } });
  const tampered = reg.data.accessToken.slice(0, -2) + "xx";
  const res = await call(env, "/v1/progress/sync",
    { token: tampered, body: { items: [] } });
  assert.equal(res.status, 401);
});

test("account deletion removes user, sessions and progress", async () => {
  const env = makeEnv();
  const reg = await call(env, "/v1/auth/register",
    { body: { email: "f@example.com", password: "senha-forte-1" } });
  await call(env, "/v1/progress/sync", { token: reg.data.accessToken,
    body: { items: [{ key: "x", value: 1, updatedAt: 1 }] } });
  const del = await call(env, "/v1/account",
    { method: "DELETE", token: reg.data.accessToken });
  assert.equal(del.status, 200);
  assert.equal(env._db.prepare("SELECT COUNT(*) c FROM users").get().c, 0);
  assert.equal(env._db.prepare("SELECT COUNT(*) c FROM sessions").get().c, 0);
  assert.equal(env._db.prepare("SELECT COUNT(*) c FROM progress_items").get().c, 0);
  const login = await call(env, "/v1/auth/login",
    { body: { email: "f@example.com", password: "senha-forte-1" } });
  assert.equal(login.status, 401);
});

test("google login refuses when not configured, reset request is generic", async () => {
  const env = makeEnv();
  const g = await call(env, "/v1/auth/google", { body: { idToken: "x.y.z" } });
  assert.equal(g.status, 503);
  const r = await call(env, "/v1/auth/reset-request",
    { body: { email: "ninguem@example.com" } });
  assert.equal(r.status, 200);
});
