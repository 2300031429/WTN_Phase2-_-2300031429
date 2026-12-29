-- Run with a MySQL administrator; local development only.
CREATE DATABASE IF NOT EXISTS studentdb CHARACTER SET utf8mb4;
CREATE DATABASE IF NOT EXISTS student_service CHARACTER SET utf8mb4;
CREATE DATABASE IF NOT EXISTS course_service CHARACTER SET utf8mb4;
CREATE DATABASE IF NOT EXISTS marks_service CHARACTER SET utf8mb4;
CREATE USER IF NOT EXISTS 'campus'@'%' IDENTIFIED BY 'campus_dev_password';
GRANT ALL PRIVILEGES ON studentdb.* TO 'campus'@'%';
GRANT ALL PRIVILEGES ON student_service.* TO 'campus'@'%';
GRANT ALL PRIVILEGES ON course_service.* TO 'campus'@'%';
GRANT ALL PRIVILEGES ON marks_service.* TO 'campus'@'%';
FLUSH PRIVILEGES;
-- Hibernate creates tables when the services boot with mysql profile.
