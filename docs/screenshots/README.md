# Postman Screenshot Checklist

Add at least these screenshots for grading:

1. `01-login-success.png`
- POST `/api/auth/login`
- Body with username/password
- Response includes JWT token

2. `02-protected-with-token.png`
- GET `/api/protected`
- Authorization header set to `Bearer <token>`
- Response shows protected data

3. `03-logout-and-invalid-token.png`
- POST `/api/auth/logout` with Bearer token
- Then retry GET `/api/protected` with same token and show 401/403

Optional extras:
- `04-login-invalid-credentials.png`
- `05-protected-without-token.png`
