# Write your MySQL query statement below
select
   round(100*sum(min(order_date)=min(customer_pref_delivery_date))over()/count(*)over(),2) immediate_percentage
from Delivery
group by customer_id limit 1