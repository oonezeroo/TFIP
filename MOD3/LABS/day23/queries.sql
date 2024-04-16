select count(*) from orders;


SELECT o.id, o.order_date, o.customer_id, od.quantity * od.unit_price as order_total_price, od.quantity * p.standard_cost as product_costprice
-- select count(*)
from orders o
left join order_details od
on od.id = o.id
left join customers c
on o.customer_id = c.id
left join products p
on p.id = od.product_id;