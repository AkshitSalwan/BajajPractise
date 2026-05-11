SELECT * FROM students WHERE age>20;

SELECT * FROM students WHERE course='BCA';

SELECT * FROM students WHERE age>20 AND course='BCA';

SELECT * FROM students WHERE age>20 OR course='MBA';

SELECT * FROM students ORDER BY age DESC;

SELECT COUNT(*) FROM students;

SELECT DISTINCT course FROM students;
