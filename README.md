# ExpenseHub — Personal Expense Tracker
React + Spring Boot + JWT + MySQL. Register, log in, and manage personal expenses. All expense queries are scoped to the authenticated user. JWTs are stored in localStorage for this local learning project; production deployment needs additional XSS/token-storage protections.

## Windows setup
Install/run MySQL, Maven and Node.js. Run database.sql in MySQL Workbench. The project targets Java 21 bytecode using the installed JDK; this does not require installing JDK 21 separately. Spring Boot 3.5.8 and its dependencies have NOT been verified on Java 27. If your JDK causes incompatibility, use a verified compatible Spring Boot release or a supported JDK with your permission.

Open PowerShell in the project root:

```powershell
cd backend
$env:DB_USER = 'root'
$env:DB_PASSWORD = Read-Host 'MySQL password'
$bytes = New-Object byte[] 48
$rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()
$rng.GetBytes($bytes)
$env:JWT_SECRET = [Convert]::ToBase64String($bytes)
mvn clean package
mvn spring-boot:run
```

The JWT secret must be at least 32 UTF-8 bytes. A new secret invalidates old sessions. Optional DB_URL overrides the default localhost MySQL connection. Keep secrets out of Git. In a second PowerShell terminal from the project root:

```powershell
cd frontend
npm install
npm run build
npm run dev
```

Open http://localhost:5173 (use localhost, not 127.0.0.1). Backend: http://localhost:8080. Hibernate creates tables in the existing database.

## API
POST /api/auth/register (name,email,password); POST /api/auth/login (email,password). Protected endpoints require Authorization: Bearer TOKEN. GET/POST /api/expenses; GET/PUT/DELETE /api/expenses/{id}; GET /api/expenses/summary. Expense fields: title, amount, category, expenseDate (YYYY-MM-DD), description. DELETE returns 204.

## Verification checklist
Register, log in, create an expense, refresh, edit it, verify totals, delete it, log out. Register another user and verify expense isolation. Try protected endpoints without a token and with another user's expense ID. Expected statuses: 401 and 404 respectively.

## Verification status
Source generated for this ZIP. Backend build and live MySQL/browser integration are unverified; Maven and MySQL are not installed in the generation environment. Java 27 runtime compatibility is unverified. No automated backend test suite is included. See final delivery notes for frontend verification status.
