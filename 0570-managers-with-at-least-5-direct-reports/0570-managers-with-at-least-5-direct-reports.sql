# Write your MySQL query statement below
select e1.name 
from Employee As e1
join Employee As e2
on e1.id=e2.managerId
group by e1.id, e1.name
having count(e2.id)>=5;