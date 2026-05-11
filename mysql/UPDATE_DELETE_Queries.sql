-- UPDATE Query - Update specific row by id
UPDATE students SET age=30 WHERE id=2;

-- Update all rows
UPDATE students SET age=25;

-- Multiple Columns
UPDATE students SET age=28, course='BTECH' WHERE id=1;

-- UPDATE with Condition
UPDATE students SET age=26 WHERE course='MBA';

-- Delete specific row by id
DELETE FROM students WHERE id=1;

-- Delete with condition
DELETE FROM students WHERE age>25;

-- DELETE All Records
DELETE FROM students;
