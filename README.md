# Expense Tracker (Full Stack)

React frontend + Java (Spring Boot) REST API + SQL database (H2).

## Run the backend (terminal 1)
```
cd server
mvn spring-boot:run
```
API: http://localhost:8080/api/expenses
Database viewer: http://localhost:8080/h2-console
(JDBC URL: jdbc:h2:file:./data/expensedb, user: sa, password empty)

## Run the frontend (terminal 2)
```
cd client
npm install
npm run dev
```
Open http://localhost:5173
