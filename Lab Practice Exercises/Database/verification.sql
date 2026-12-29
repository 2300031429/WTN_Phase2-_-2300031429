USE studentdb;
SHOW TABLES;
SELECT student_id, student_name, department, email, marks FROM students;
SELECT * FROM students WHERE department = 'CSE';
SELECT * FROM students WHERE marks > 75 ORDER BY marks DESC;
SELECT department, COUNT(*) AS total, ROUND(AVG(marks),2) AS average_marks FROM students GROUP BY department;
SELECT * FROM students ORDER BY student_name LIMIT 5 OFFSET 0;
-- Run these after linking address/department/courses through relationship endpoints:
SELECT * FROM student_courses;
SELECT * FROM departments;
USE student_service;
SHOW TABLES;
SELECT * FROM students;
USE course_service;
SELECT * FROM courses;
USE marks_service;
SELECT * FROM marks;
SELECT * FROM notification;
