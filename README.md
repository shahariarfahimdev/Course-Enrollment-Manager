# Course Enrollment Manager

A JavaFX desktop application developed from my CST 3613 coursework. Its dual-panel dashboard displays registered and available courses side by side.

## Features
- Database login and student ID lookup
- Add and delete course enrollments
- Refresh both course lists
- MySQL persistence through JDBC and prepared statements

## Run locally
1. Install JDK 21 or 24, Maven, and MySQL Server.
2. Execute `database/setup.sql` on your local MySQL server.
3. Run `mvn clean javafx:run` from the repository root.
4. Enter your local MySQL username and password, then student ID `STU1001` or `STU1002`.

The database is `course_enrollment_demo` on localhost port 3306. All sample records are fictional. Student ID lookup is not production authentication. Use only a local demo database.

## Technology
Java, JavaFX, JDBC, MySQL, Maven.

The original coursework interface was demonstrated in Eclipse. This portable adaptation has not yet been integration-tested against MySQL. It is a desktop application, not a GitHub Pages website.

<img width="427" height="471" alt="11" src="https://github.com/user-attachments/assets/e3766561-4984-4755-8fb0-e1f6fab21589" />
<img width="867" height="656" alt="Course-Enrollment-Manager" src="https://github.com/user-attachments/assets/ea617f1a-68f6-49a0-bf92-778f63bdb690" />

## Portfolio navigation

**Applied development · Project 10 of 27.** JavaFX enrollment management with MySQL.

[Browse projects in recommended order](https://github.com/shahariarfahimdev/ShahariarFahimDev-Studio#project-index--recommended-viewing-order).
