# Gym Management — Cloud Backend (MVP slice 1)

This is the cloud backend for the Gym app. It is **multi-tenant**: each gym
registers its own account and can only ever see its own data. Passwords are
hashed, and logins use a JWT token.

**What's included:** the full API for the app — sign-up, log-in, and every
module: members, membership plans, payments (with assign/renew membership),
trainers, trainer attendance, trainer salary, expenses, and a computed dashboard
(totals + net profit). Everything is scoped per gym. Money is stored as whole taka.

---

## What you need

1. **Java 17** (JDK 17).
2. **MySQL 8** running on your machine. Remember its `root` password.
3. Easiest way to run: **IntelliJ IDEA Community Edition** (free). It bundles
   Maven, so you don't have to install anything else.

## Step 1 — Tell the app your MySQL password

Open `src/main/resources/application.properties` and change this line to your
real MySQL password:

```
spring.datasource.password=CHANGE_ME
```

(You don't need to create the database by hand — it auto-creates as `gymdb`
on first run, and the tables are created automatically too.)

## Step 2 — Run it

**With IntelliJ:** File → Open → select the `gym-backend` folder → wait for it
to finish importing → open `GymBackendApplication.java` → click the green ▶ Run
button.

**Or from a terminal** (if you have Maven installed):

```
mvn spring-boot:run
```

When it starts you'll see log lines ending around `Started GymBackendApplication`.
The server is now running at `http://localhost:8080`.

## Step 3 — Test it

Register a gym (creates the gym + owner account, returns a token):

```
curl -X POST http://localhost:8080/api/register \
  -H "Content-Type: application/json" \
  -d '{"gymName":"Iron Gym","ownerName":"Karim","email":"karim@example.com","password":"secret123"}'
```

Log in (same result — a token):

```
curl -X POST http://localhost:8080/api/login \
  -H "Content-Type: application/json" \
  -d '{"email":"karim@example.com","password":"secret123"}'
```

Copy the `token` value from the response. Every other request must send it as
`Authorization: Bearer <token>`.

List members (empty at first):

```
curl http://localhost:8080/api/members \
  -H "Authorization: Bearer PASTE_TOKEN_HERE"
```

Add a member:

```
curl -X POST http://localhost:8080/api/members \
  -H "Authorization: Bearer PASTE_TOKEN_HERE" \
  -H "Content-Type: application/json" \
  -d '{"fullName":"Rahim Uddin","phone":"01700000000","gender":"Male","address":"Dhaka"}'
```

If you register a *second* gym with a different email, it will have its own
separate member list — that's the multi-tenant isolation working.

---

## Notes / before going live

- **Change the JWT secret.** In `application.properties`, set `app.jwt.secret`
  to a long random string (at least 32 characters).
- **Use a strong MySQL password**, not the default.
- **HTTPS** is needed once this is on a real server (not localhost). That's part
  of the deployment step we'll do later.
- The Android app still runs in **demo mode**. Pointing the app at this backend
  (replacing the demo data source with real network calls + storing the token)
  is a separate step we'll do after the remaining endpoints are built.

## Structure (so you can see the pattern)

```
model/        -> database tables (Gym, User, Member)
repository/   -> database access (Spring Data, auto-implemented)
service/      -> the logic (AuthService, MemberService)
controller/   -> the URLs the app calls (/api/login, /api/members, ...)
security/     -> JWT token creation + checking
config/       -> security rules (which URLs need a login)
```

Each future module = one entity + one repository + one service + one controller,
copied from the Members example.
