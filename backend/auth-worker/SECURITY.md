# MentorIA account service — security checklist

Implemented and covered by `test/auth.test.mjs` (7 tests):

- [x] Passwords hashed with PBKDF2-SHA256 (Web Crypto), 100,000 iterations,
      unique 16-byte salt per user. Plain passwords are never stored or logged.
- [x] Login runs the same hashing work for unknown accounts and returns a
      generic error, so accounts cannot be enumerated by timing or message.
- [x] Rate limiting per account+IP: lockout after 5 failures in 15 minutes,
      with growing backoff up to 1 hour. Same protection on web deletion.
- [x] Short-lived access tokens (15 minutes, HMAC-SHA256 signed). Refresh
      tokens are opaque, stored only as SHA-256 hashes, rotated on every use;
      reuse of a rotated token revokes the whole session family.
- [x] Logout revokes the refresh token on the server.
- [x] Google ID tokens verified on the server against Google JWKS
      (RS256 signature, issuer, audience, expiry, verified email).
- [x] All D1 queries are parameterized; every progress/account route checks
      the authenticated user and only touches that user's rows.
- [x] Secrets (`AUTH_SECRET`, Google client ID, email provider key) live in
      Cloudflare Worker secrets, never in this repository.
- [x] Minimal data collection: name, email and study progress only.
- [x] Account deletion (in app and public web page) removes the user,
      sessions, reset tokens and all synced progress.
- [x] Password reset tokens are single-use, expire in 1 hour, are stored
      hashed, and reset revokes all sessions. The request endpoint always
      answers generically.
- [x] App stores the refresh token encrypted with an Android Keystore
      AES-GCM key; the access token stays in memory only. All traffic HTTPS.

Pending external setup (not code):

- [ ] `GOOGLE_CLIENT_ID` secret + `GOOGLE_WEB_CLIENT_ID` build field, after
      registering the OAuth clients in Google Cloud.
- [ ] `RESEND_API_KEY` + `EMAIL_FROM` secrets and a domain with SPF/DKIM so
      password-reset emails are actually delivered.
