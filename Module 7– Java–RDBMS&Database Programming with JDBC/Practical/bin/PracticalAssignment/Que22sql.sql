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
