# Smart Employee Leave & Attendance Management System

A web-based Employee Leave & Attendance Management System built with **Java, JDBC, MySQL, HTML, CSS, and JSP/Servlets**. It lets employees register, log in, apply for leave, and mark daily attendance, while an admin can review and approve/reject leave requests.

## Features

- Employee registration and login (session-based authentication)
- Apply for leave (Sick / Casual / Earned) with from-date, to-date, and reason
- View leave history with live status (Pending / Approved / Rejected)
- Admin dashboard to view all employees' leave requests and approve or reject them
- Daily attendance marking (one entry per employee per day)
- Attendance history view, per employee or across all employees for admin
- Full CRUD operations backed by a MySQL database via JDBC
- Clean, responsive HTML/CSS interface

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 11 |
| Web Layer | Servlets + JSP (JSTL for view logic) |
| Database | MySQL |
| Data Access | JDBC (DAO pattern, PreparedStatements) |
| Frontend | HTML5, CSS3 |
| Build Tool | Maven |
| Server | Apache Tomcat (via tomcat7-maven-plugin) |

## Architecture

The project follows a simple layered MVC-style structure:

```
Browser (JSP/HTML/CSS)
        |
   Servlets (Controller)
        |
   DAO classes (Data Access)
        |
   MySQL Database (via JDBC)
```

- **Model** – `Employee`, `LeaveRequest`, `Attendance` (plain Java objects mirroring the DB tables)
- **DAO** – `EmployeeDAO`, `LeaveDAO`, `AttendanceDAO` (all SQL lives here, using `PreparedStatement` to prevent SQL injection)
- **Controller** – Servlets (`RegisterServlet`, `LoginServlet`, `ApplyLeaveServlet`, `ViewLeaveServlet`, `ApproveLeaveServlet`, `MarkAttendanceServlet`, `ViewAttendanceServlet`, `LogoutServlet`)
- **View** – JSP pages (`index`, `register`, `login`, `dashboard`, `applyLeave`, `viewLeave`, `attendance`) styled with a shared `style.css`

## Project Structure

```
EmployeeLeaveAttendanceSystem/
├── pom.xml
├── database/
│   └── schema.sql
├── src/main/java/com/leaveapp/
│   ├── model/        (Employee, LeaveRequest, Attendance)
│   ├── util/          (DBConnection)
│   ├── dao/           (EmployeeDAO, LeaveDAO, AttendanceDAO)
│   └── servlet/        (Register, Login, Logout, ApplyLeave, ViewLeave, ApproveLeave, MarkAttendance, ViewAttendance)
└── src/main/webapp/
    ├── index.jsp, login.jsp, register.jsp, dashboard.jsp
    ├── applyLeave.jsp, viewLeave.jsp, attendance.jsp
    ├── css/style.css
    └── WEB-INF/web.xml
```

## Database Schema

Three tables: `employee`, `leave_request`, `attendance`. Full DDL is in [`database/schema.sql`](database/schema.sql).

## Setup & Run Locally

1. **Clone the repo**
   ```bash
   git clone <your-repo-url>
   cd EmployeeLeaveAttendanceSystem
   ```

2. **Create the database**
   ```bash
   mysql -u root -p < database/schema.sql
   ```

3. **Update DB credentials**
   Open `src/main/java/com/leaveapp/util/DBConnection.java` and set your MySQL username/password.

4. **Build and run**
   ```bash
   mvn clean package
   mvn tomcat7:run
   ```

5. **Open in browser**
   ```
   http://localhost:8080/leaveapp/
   ```

6. **Testing the admin flow**
   Register a normal account first, then promote it to admin directly in MySQL:
   ```sql
   UPDATE employee SET role = 'ADMIN' WHERE email = 'youradmin@example.com';
   ```
   Log back in with that account to see the approval controls on the "View Leave" page.

## Possible Future Enhancements

- Password hashing (bcrypt) instead of plain text
- Email notifications on leave approval/rejection
- Leave balance tracking per employee per year
- Pagination for large attendance/leave tables
- REST API + frontend framework (React/Angular) instead of JSP

## Author

Built as a personal project to practice full-stack Java web development (Servlets, JSP, JDBC, MySQL).
