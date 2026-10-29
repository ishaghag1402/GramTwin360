GramTwin360 - Final duplicate-dashboard fix

This package preserves the existing dashboard.html and HomeController dashboard implementation.
The duplicate DashboardController.java has been removed because it also mapped GET /dashboard,
which caused Spring's Ambiguous mapping startup error.

Before running locally:
1. Open PowerShell in the project folder.
2. Set the Aiven password in that terminal:
   $env:DB_PASSWORD = Read-Host "Enter Aiven MySQL password"
   Enter the password when prompted (characters are not displayed).
3. Verify application.properties contains:
   spring.datasource.password=${DB_PASSWORD}
4. Run:
   mvn spring-boot:run
5. Open http://localhost:8080/login

Keep DB_PASSWORD private. Do not commit actual passwords to GitHub.
This fix addresses the duplicate /dashboard mapping. Database login must still succeed for the app to start.
