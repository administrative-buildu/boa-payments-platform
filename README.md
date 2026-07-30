# BoA Payments Platform — BuildU starter (Backend / Java + Spring Boot)

This is your starting codebase for the Bank of America backend track on
BuildU. It's a small Spring Boot service with three known gaps — each one
matches a real BuildU ticket.

> **Before relying on this repo:** this code was written directly, not
> generated from a compiled build (no Maven/JDK network access was available
> where it was created). Run `mvn clean install` locally first and fix
> anything that doesn't compile before treating it as a working starting
> point.

## Running it locally
```bash
mvn spring-boot:run
```

## Running the tests
```bash
mvn test
```
Two tests in `CartServiceTest` are written to **fail on purpose** against the
starter code — that's the bug the "total is sometimes wrong" ticket asks you
to fix.

## Ticket → code map
| BuildU ticket | File |
|---|---|
| Write a spec: add rate limiting to the login endpoint | `auth/LoginController.java` |
| Bug triage: total is sometimes wrong | `cart/CartService.java` (+ `CartServiceTest.java`) |
| Write a spec: add search to the product catalog | `catalog/CatalogController.java` |

## Workflow
1. Pick a ticket on your BuildU board.
2. Create a branch: `git checkout -b ticket/<name>`.
3. Implement the change in the relevant file above.
4. Open a PR against `main` in **your own copy of this repo**. In the PR
   description, cover the goal, your approach, edge cases you handled, and
   any risks/tradeoffs — that's what gets graded alongside the code itself.
5. Paste the PR URL into BuildU when you submit the ticket.
6. Once it passes review, **merge your own PR into `main`** before starting
   the next ticket, so later tickets build on the updated code.
