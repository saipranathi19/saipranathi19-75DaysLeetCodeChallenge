CREATE FUNCTION getNthHighestSalary(N INT) RETURNS INT
BEGIN
   SET N = N-1;
  RETURN (
    select DISTINCT salary
    from employee
    order by salary desc
    limit 1 OFFSET N
      # Write your MySQL query statement below.

  );
END