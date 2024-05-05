-- select db
use northwind;

-- how many records in customers table
select count(*) from customers;


-- how many records in orders table
select count(*) from orders;

describe customers;

describe orders;

-- Task 1 get a list of customers
select * from customers limit 5 offset 0;

-- Task2 get details of a customer with customer's ID
select * from customers where id = 5;

-- Task 3 get all orders for a customer
select c.id as c_id, c.first_name as c_fn, c.last_name AS c_ln, o.tax_rate as o_otrate, o.order_date as o_odate 
from customers c, orders o 
where c.id = o.customer_id and c.id=3;  

-- inner join for customers and orders table
select c.id, c.first_name, c.last_name, o.tax_rate, o.order_date, o.payment_type
from customers c, orders o
where c.id = o.customer_id
and o.payment_type='Cash'


