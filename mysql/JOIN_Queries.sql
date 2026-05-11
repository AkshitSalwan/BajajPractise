-- Create Courses Table for JOIN examples
CREATE TABLE courses (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100),
    duration INT
);

-- INNER JOIN - Get students and their course details
SELECT s.id, s.name, s.age, c.course_name, c.duration
FROM students s
INNER JOIN courses c ON s.course = c.course_name;

-- LEFT JOIN - All students with course details (if available)
SELECT s.id, s.name, s.age, c.course_name FROM students s
LEFT JOIN courses c ON s.course = c.course_name;

-- RIGHT JOIN - All courses with student details (if available)
SELECT s.id, s.name, c.course_name FROM students s
RIGHT JOIN courses c ON s.course = c.course_name;
