use testdb;

CREATE TABLE employees (
    emp_id INT PRIMARY KEY,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    department VARCHAR(50)
);

INSERT INTO employees (emp_id, first_name, last_name, department)
VALUES
(1, 'John', 'Doe', 'HR'),
(2, 'Jane', 'Smith', 'IT'),
(3, 'Alice', 'Johnson', 'Finance');

DELIMITER $$

CREATE PROCEDURE GetEmployeeFullName(
    IN empId INT,
    OUT fullName VARCHAR(100)
)
BEGIN
    SELECT CONCAT(first_name, ' ', last_name)
    INTO fullName
    FROM employees
    WHERE emp_id = empId;
END $$

DELIMITER ;

CALL GetEmployeeFullName(2, @empName);
SELECT @empName AS EmployeeName;

