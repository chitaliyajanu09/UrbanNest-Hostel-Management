# UrbanNest Hostel Management System

A Spring Boot 3 + Java 17 starter project for hostel management.

## Included in this version
- Public home page, student registration and login
- Spring Security authentication with BCrypt password hashing
- Role-based access rules (`STUDENT`, `ADMIN`)
- Student dashboard and responsive beige/brown UI
- Password show/hide eye icon on login, password and confirm password
- Student/parent mobile number fields
- Admin-only registered-account list
- Starter pages for Rooms, Mess, Library & Study, Fees and Complaints
- MySQL/JPA persistence

## Requirements
- JDK 17+
- Eclipse IDE (with Spring Tools) or another Java IDE
- Maven (Eclipse can use the bundled Maven)
- MySQL Server

## Setup in Eclipse
1. Extract the ZIP.
2. Open Eclipse → **File → Import → Maven → Existing Maven Projects**.
3. Select the extracted `UrbanNest-Hostel-Management` folder and finish.
4. Start MySQL Server.
5. Open `src/main/resources/application.properties` and replace `YOUR_MYSQL_PASSWORD` with your MySQL root password. If your MySQL username is not `root`, update it too.
6. Right-click `UrbanNestApplication.java` → **Run As → Spring Boot App** (or Java Application).
7. Open `http://localhost:8080`.

The database `urbannest_db` is created automatically if the MySQL user has permission.

## First admin account
Public registration intentionally creates `STUDENT` accounts only. For a development admin account, register normally, then update that account's `role` in MySQL:

```sql
USE urbannest_db;
UPDATE hostel_users SET role='ADMIN' WHERE email='your-admin-email@example.com';
```
Log out and log in again so the new role is loaded.

## SMS notifications
The project stores student and parent mobile numbers, but live SMS sending is **not activated**. To send real SMS, choose an India-supported SMS provider, complete its account/KYC and DLT requirements, then add credentials and an SMS service integration. Never put API keys in source control. SMS provider charges may apply.

## Important scope note
The Rooms, Mess, Library, Fees and Complaints links currently open polished starter pages. Their database workflows (allocation, fee transactions, complaint status, menus, etc.) are the next implementation phase; they are not represented as completed business logic in this starter ZIP.
