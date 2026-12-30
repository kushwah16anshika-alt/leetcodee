# Write your MySQL query statement below
select 
      date_id,
      make_name,
      count(distinct lead_id) as unique_leads,
      COUNT(DISTINCT partner_id) AS unique_partners
from DailySales
GROUP BY date_id, make_name;