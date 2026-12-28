-- Write your PostgreSQL query statement below
SELECT  max(salary) as SecondHighestSalary from employee where salary<(SELECT  max(salary) from employee) ;