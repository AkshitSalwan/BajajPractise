-- Create Students Table
CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    age INT,
    course VARCHAR(100)
);

-- Insert Sample Data
INSERT INTO students VALUES
(1, 'Akshit', 20, 'BCA'),
(2, 'himanshu', 21, 'BCA'),
(3, 'Aman', 22, 'MBA'),
(4, 'Vikas', 23, 'BCA');
