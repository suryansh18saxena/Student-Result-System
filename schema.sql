-- schema.sql
CREATE DATABASE IF NOT EXISTS student_results;
USE student_results;

CREATE TABLE IF NOT EXISTS students (
  student_id INT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  course VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS results (
  result_id INT PRIMARY KEY AUTO_INCREMENT,
  student_id INT NOT NULL,
  marks INT NOT NULL,
  grade VARCHAR(4) NOT NULL,
  FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE
);

-- sample data
INSERT INTO students (name, course) VALUES ('Aman Kumar', 'CSE'), ('Riya Sharma', 'ECE');
INSERT INTO results (student_id, marks, grade) VALUES (1, 85, 'A'), (2, 72, 'B');
