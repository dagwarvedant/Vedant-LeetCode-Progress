# Write your MySQL query statement below
Select max(salary) as SecondHighestSalary from (SELECT salary,dense_rank() over(order by salary desc) as rnk from Employee)as temp
where rnk=2;