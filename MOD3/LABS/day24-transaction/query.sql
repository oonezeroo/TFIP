use orders;

describe customers;
describe orders;
describe order_details;

insert into customers
(name, email)
values ('fred', 'fred@email.com');

SELECT LAST_INSERT_ID() INTO @customer_id;

insert into orders
(customer_id, delivery_date, rush, comments)
values
(@customer_id, '1990-12-11', 1, null);

SELECT LAST_INSERT_ID() INTO @order_id;


insert into order_details
(order_id, item, quantity)
values
(@order_id, 'apple', 3);

select * 
from order_details od
left join orders o on od.order_id = o.order_id
left join customers c on o.customer_id = c.customer_id;



