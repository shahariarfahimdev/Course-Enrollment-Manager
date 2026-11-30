CREATE DATABASE IF NOT EXISTS course_enrollment_demo;
USE course_enrollment_demo;
CREATE TABLE IF NOT EXISTS Students (studentId VARCHAR(20) PRIMARY KEY, firstName VARCHAR(25) NOT NULL, lastName VARCHAR(25) NOT NULL);
CREATE TABLE IF NOT EXISTS Course (courseID VARCHAR(20) PRIMARY KEY, title VARCHAR(100) NOT NULL);
CREATE TABLE IF NOT EXISTS Enrollment (studentId VARCHAR(20) NOT NULL, courseId VARCHAR(20) NOT NULL, dateRegistered DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP, grade VARCHAR(2), PRIMARY KEY(studentId,courseId), FOREIGN KEY(studentId) REFERENCES Students(studentId), FOREIGN KEY(courseId) REFERENCES Course(courseID));
INSERT IGNORE INTO Students VALUES ('STU1001','Demo','Student'),('STU1002','Sample','Student');
INSERT IGNORE INTO Course VALUES ('CST3613','Application Management with Database'),('CST01','Intro Java Programming'),('CS102','Data Structures'),('CS103','Algorithms'),('CS471','Cloud Security'),('CST02','Advanced Java'),('CST03','Intro C++'),('ACC11','Accounting'),('BUS35','Strategic Management'),('AFR12','African Literature');
INSERT IGNORE INTO Enrollment (studentId,courseId) VALUES ('STU1001','CST3613'),('STU1001','CST01');
