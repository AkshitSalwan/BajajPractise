-- COUNT - Count number of students
SELECT COUNT(*) AS total_students FROM students;

-- COUNT with WHERE clause
SELECT COUNT(*) AS bca_students FROM students WHERE course='BCA';

-- SUM - Sum of ages
SELECT SUM(age) AS total_age FROM students;

-- AVG - Average age
SELECT AVG(age) AS average_age FROM students;

-- MAX - Maximum age
SELECT MAX(age) AS max_age FROM students;

-- MIN - Minimum age
SELECT MIN(age) AS min_age FROM students;

-- GROUP BY - Count students by course
SELECT course, COUNT(*) AS count FROM students GROUP BY course;

-- GROUP BY with HAVING - Courses with more than 1 student
SELECT course, COUNT(*) AS count FROM students GROUP BY course HAVING COUNT(*) > 1;

-- Aggregate with WHERE and GROUP BY
SELECT course, AVG(age) AS average_age FROM students WHERE age > 20 GROUP BY course;
