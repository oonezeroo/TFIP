-- Counting the number of distinct job IDs in the employees table
SELECT COUNT(DISTINCT job_id) 
-- Selecting data from the employees table
FROM employees;

-- Calculating the total sum of salaries for all employees
SELECT SUM(salary) 
-- Selecting data from the employees table
FROM employees;

-- Counting the number of employees for each job ID
SELECT job_id, COUNT(*) 
-- Selecting data from the employees table
FROM employees 
-- Grouping the result set by the job_id column
GROUP BY job_id;


SELECT MAX(salary) - MIN(salary) DIFFERENCE 
-- Selecting data from the employees table
FROM employees;


SELECT manager_id, MIN(salary) 
-- Selecting data from the employees table
FROM employees 
-- Filtering the result set to include only rows where manager_id is not NULL
WHERE manager_id IS NOT NULL 
-- Grouping the result set by manager_id
GROUP BY manager_id 
-- Sorting the result set by the minimum salary in descending order
ORDER BY MIN(salary) DESC;


-- Calculating the total salary for each department
SELECT department_id, SUM(salary) 
-- Selecting data from the employees table
FROM employees 
-- Grouping the result set by department_id
GROUP BY department_id;


-- Retrieving the maximum salary for each job title, filtering out job titles where the maximum salary is less than 4000
SELECT job_id, MAX(salary) 
-- Selecting data from the employees table
FROM employees 
-- Grouping the result set by job_id
GROUP BY job_id 
-- Filtering the result set to include only groups where the maximum salary is greater than or equal to 4000
HAVING MAX(salary) >= 4000;


-- Calculating the average salary and counting the number of employees for each department, filtering out departments with fewer than 10 employees
SELECT department_id, AVG(salary), COUNT(*) 
-- Selecting data from the employees table
FROM employees 
-- Grouping the result set by department_id
GROUP BY department_id
-- Filtering the result set to include only groups where the count of employees is greater than 10
HAVING COUNT(*) > 10;


-- Selecting the first name, last name, and salary of employees whose salary is higher than that of the employee with the last name 'Bull'
SELECT FIRST_NAME, LAST_NAME, SALARY 
-- Selecting data from the employees table
FROM employees 
-- Filtering the result set to include only employees whose salary is higher than the salary of the employee with the last name 'Bull'
WHERE SALARY >
    -- Subquery to fetch the salary of the employee with the last name 'Bull'
    (SELECT salary FROM employees WHERE last_name = 'Bull');
    
    
-- Selecting the first name and last name of employees 
SELECT first_name, last_name 
-- Selecting data from the employees table
FROM employees 
-- Filtering the result set to include only employees whose department_id is in the set of department_ids where the department_name is 'IT'
WHERE department_id 
IN (SELECT department_id FROM departments WHERE department_name='IT');



-- Selecting the first name and last name of employees 
SELECT first_name, last_name 
-- Selecting data from the employees table
FROM employees 
-- Filtering the result set to include only employees whose manager_id is in the set of employee_ids 
-- where the department_id is in the set of department_ids associated with locations in the US
WHERE manager_id in 
    (SELECT employee_id 
    -- Subquery to select employee_ids from the employees table
    FROM employees 
    -- Filtering the employee_ids to include only those associated with departments 
    -- where the location_id is in the set of location_ids associated with countries having country_id 'US'
    WHERE department_id 
    IN 
        (SELECT department_id 
        -- Subquery to select department_ids from the departments table
        FROM departments 
        -- Filtering the department_ids to include only those associated with locations 
        -- where the country_id is 'US'
        WHERE location_id 
        IN 
            (SELECT location_id 
            -- Subquery to select location_ids from the locations table
            FROM locations 
            -- Filtering the location_ids to include only those associated with countries 
            -- having country_id 'US'
            WHERE country_id='US')
        )
    );
    
    
    
-- Selecting the first name and last name of employees 
SELECT first_name, last_name 
-- Selecting data from the employees table
FROM employees 
-- Filtering the result set to include only employees whose employee_id is in the set of manager_ids
WHERE (employee_id IN 
-- Subquery to select manager_ids from the employees table
    (SELECT manager_id FROM employees)
);



-- Selecting the first name, last name, and salary of employees 
SELECT first_name, last_name, salary 
-- Selecting data from the employees table
FROM employees 
-- Filtering the result set to include only employees whose salary is greater than the average salary of all employees
WHERE salary >
    -- Subquery to calculate the average salary from the employees table
    (SELECT AVG(salary) FROM employees);
    
    
    
    
    -- Selecting the first name, last name, and salary of employees 
SELECT first_name, last_name, salary 
-- Selecting data from the employees table
FROM employees 
-- Filtering the result set to include only employees whose salary matches the minimum salary defined for their job position
WHERE employees.salary = 
    -- Subquery to select the minimum salary for each job position from the jobs table
    (SELECT min_salary
    FROM jobs
    -- Matching the job_id of each employee with the job_id in the jobs table
    WHERE employees.job_id = jobs.job_id);
    
    
    
    -- Selecting the first name, last name, and salary of employees 
SELECT first_name, last_name, salary 
-- Selecting data from the employees table
FROM employees 
-- Filtering the result set to include only employees whose salary is higher than that of the employee with the last name 'Bell'
WHERE salary >
    -- Subquery to fetch the salary of the employee with the last name 'Bell'
    (SELECT salary FROM employees WHERE last_name = 'Bell') 
-- Sorting the result set in ascending order based on the first name of employees
ORDER BY first_name;


-- Selecting the first name, last name, job ID, and salary of employees 
SELECT first_name, last_name, job_id, salary 
-- Selecting data from the employees table
FROM employees 
-- Filtering the result set to include only employees whose salary is greater than all salaries of employees with job_id 'SH_CLERK'
WHERE salary >
    -- Subquery to select all salaries of employees with job_id 'SH_CLERK' and compare with each employee's salary
    ALL (SELECT salary FROM employees WHERE job_id = 'SH_CLERK') 
-- Sorting the result set in ascending order based on salary
ORDER BY salary;





SELECT e.first_name, e.last_name, e.salary
FROM employees e
INNER JOIN (
  SELECT department_id, AVG(salary) AS dept_avg_salary
  FROM employees
  GROUP BY department_id
) dept_avg ON e.department_id = dept_avg.department_id
WHERE e.salary > dept_avg.dept_avg_salary;




-- Selecting the first name and last name of employees who are not managers 
SELECT b.first_name, b.last_name 
-- Selecting data from the employees table, aliasing it as 'b'
FROM employees b 
-- Filtering the result set to include only employees who are not managers
WHERE NOT EXISTS 
    -- Subquery to check if there is no employee with manager_id equal to the employee_id of each employee in the outer query
    (SELECT 'X' FROM employees a WHERE a.manager_id = b.employee_id);
    
    
    
    -- Selecting the employee_id and first name of employees
SELECT employee_id, first_name 
-- Selecting data from the employees table, aliasing it as 'A'
FROM employees AS A 
-- Filtering the result set to include only employees whose salary is greater than the average salary of their department
WHERE salary >
    -- Subquery to calculate the average salary for each department and compare with each employee's salary
    (SELECT AVG(salary) FROM employees WHERE department_id = A.department_id);



select * from employees
where MOD(employee_id, 2) =0 order by employee_id; 


-- Selecting distinct salaries from the employees table for which there are exactly 5 distinct salaries greater than or equal to it
SELECT DISTINCT salary 
-- Selecting data from the employees table, aliasing it as 'e1'
FROM employees e1 
-- Filtering the result set to include only those salaries for which there are exactly 5 distinct salaries greater than or equal to it
WHERE 5 = 
    -- Subquery to count the number of distinct salaries greater than or equal to each salary
    (SELECT COUNT(DISTINCT salary) 
    -- Selecting data from the employees table, aliasing it as 'e2'
    FROM employees e2 
    -- Filtering the result set to include only distinct salaries greater than or equal to the salary in the outer query (e1.salary)
    WHERE e2.salary >= e1.salary); 
    
    
-- Selecting distinct salaries from the employees table for which there are exactly 4 distinct salaries less than or equal to it
SELECT DISTINCT salary 
-- Selecting data from the employees table, aliasing it as 'e1'
FROM employees e1 
-- Filtering the result set to include only those salaries for which there are exactly 4 distinct salaries less than or equal to it
WHERE 4 = 
    -- Subquery to count the number of distinct salaries less than or equal to each salary
    (SELECT COUNT(DISTINCT salary) 
    -- Selecting data from the employees table, aliasing it as 'e2'
    FROM employees e2 
    -- Filtering the result set to include only distinct salaries less than or equal to the salary in the outer query (e1.salary)
    WHERE e2.salary <= e1.salary);
    
    
    
SELECT salary
FROM (
    SELECT salary, ROW_NUMBER() OVER (ORDER BY salary) AS rownum
    FROM (
        SELECT DISTINCT salary
        FROM employees
    ) AS distinct_salaries
) AS ranked_salaries
WHERE rownum = 4;


-- Selecting all columns from a subset of the employees table, ordered by employee_id in descending order, and limiting the result to the first 10 rows
SELECT * FROM (
    SELECT * FROM employees ORDER BY employee_id DESC LIMIT 10
) sub 
-- Sorting the result set from the subset in ascending order based on employee_id
ORDER BY employee_id ASC;



-- Selecting all columns from the departments table 
SELECT * 
-- Selecting data from the departments table
FROM departments 
-- Filtering the result set to include only departments whose department_id is not present in the set of department_ids associated with employees
WHERE department_id 
NOT IN 
    -- Subquery to select department_ids from the employees table
    (select department_id FROM employees);



-- Selecting distinct salary values from the employees table 
SELECT DISTINCT salary 
-- Selecting data from the employees table, aliasing it as 'a'
FROM employees a 
-- Filtering the result set to include only salary values where there are at most 3 distinct salary values greater than or equal to it
WHERE 3 >= 
    -- Subquery to count the number of distinct salaries greater than or equal to each salary
    (SELECT COUNT(DISTINCT salary) 
    -- Selecting data from the employees table, aliasing it as 'b'
    FROM employees b 
    -- Filtering the result set to include only distinct salaries greater than or equal to the salary in the outer query (a.salary)
    WHERE b.salary >= a.salary) 
-- Sorting the result set in descending order based on salary
ORDER BY a.salary DESC;