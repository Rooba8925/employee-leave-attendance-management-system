# Interview Prep Notes — Employee Leave & Attendance Management System

Use this to talk through the project confidently even without a live demo. Read it once out loud before your interview.

## 30-second summary (say this first)

"I built a web-based Employee Leave and Attendance Management System using Java Servlets, JSP, and JDBC, backed by a MySQL database. Employees can register, log in, apply for leave, and mark daily attendance. There's also an admin role that can review and approve or reject leave requests. It's a layered design — JSP for the views, Servlets as controllers, DAO classes for all the database access, and plain Java model classes mirroring my tables."

## How it's structured (MVC-style)

- **Model** — `Employee`, `LeaveRequest`, `Attendance` classes. Just fields + getters/setters, one per database table.
- **View** — JSP pages (login, register, dashboard, apply leave, view leave, attendance) with a shared CSS file.
- **Controller** — Servlets. Each servlet handles one action (e.g. `LoginServlet` only handles login, `ApplyLeaveServlet` only handles submitting leave).
- **DAO (Data Access Object)** — `EmployeeDAO`, `LeaveDAO`, `AttendanceDAO`. All my raw SQL lives here, nowhere else. This keeps database code separate from web/controller code.

## Walking through the flows

**Registration & Login**
1. User fills the register form → `RegisterServlet` reads the form fields → `EmployeeDAO.registerEmployee()` runs an `INSERT` with a `PreparedStatement`.
2. On login, `LoginServlet` calls `EmployeeDAO.validateLogin()`, which checks email+password against the DB. If it matches, I create an `HttpSession` and store `empId`, `empName`, and `role` in it — that session is what keeps the user "logged in" across pages.

**Apply Leave → Approve/Reject (this is the core CRUD flow)**
1. Employee submits the leave form → `ApplyLeaveServlet` inserts a row into `leave_request` with status `PENDING`.
2. `ViewLeaveServlet` checks the role in the session: if `EMPLOYEE`, it only fetches that person's leaves; if `ADMIN`, it fetches everyone's leaves (with a SQL JOIN to also pull the employee's name).
3. On the admin's view, each pending row has Approve/Reject links that hit `ApproveLeaveServlet`, which runs an `UPDATE` on `status`.

**Attendance**
1. Employee clicks "Mark Today's Attendance" → `MarkAttendanceServlet` first checks `isAlreadyMarked()` so the same person can't mark twice in one day, then inserts a row.
2. `ViewAttendanceServlet` shows history, same employee-vs-admin split as leave.

## CRUD mapping (they'll likely ask "where's your CRUD?")

| Operation | Where |
|---|---|
| Create | Register employee, apply leave, mark attendance |
| Read | Login validation, view leave list, view attendance list |
| Update | Approve/reject leave (status field) |
| Delete | Not implemented in v1 — mention this as a natural next step (e.g. admin deleting old rejected requests) |

## Likely interview questions and how to answer

**"Why Servlets/JSP and not Spring Boot?"**
"I wanted to understand the fundamentals of how Java web apps work under the hood — request/response lifecycle, session management, the Servlet container — before jumping to a framework that does a lot of that for you. Spring Boot would be my next step to build on this."

**"How did you prevent SQL injection?"**
"Every query goes through `PreparedStatement` with parameterized placeholders — I never concatenate user input directly into SQL strings."

**"How does session management work here?"**
"On successful login I create an `HttpSession` and store the employee's ID, name, and role. Every protected servlet and JSP checks `session.getAttribute("empId")` at the top — if it's null, I redirect back to the login page."

**"How would you scale or improve this?"**
"A few things: hash passwords instead of storing plain text, add pagination for large tables, move to a REST API with a separate frontend, and add connection pooling instead of opening a new JDBC connection per request."

**"What was the hardest part?"**
Pick something true for you — a common honest answer: "Getting the admin-vs-employee logic right in the DAO layer, since the same JSP page needed to render differently depending on the role stored in the session."

**"Walk me through your database design."**
"Three tables: `employee`, `leave_request`, and `attendance`. Both `leave_request` and `attendance` have a foreign key `emp_id` back to `employee`, so it's a simple one-to-many relationship — one employee can have many leave requests and many attendance records."

## If they ask you to run it live

Be upfront: "I've built and tested this on my machine, but I reformatted/don't have the environment set up on this laptop right now — I'm happy to walk you through the code and logic instead, or share my screen recording / GitHub repo." Confidence in explaining the *logic* matters more than a live demo.
