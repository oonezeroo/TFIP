-- select c.first_name, r.rental_date, r.staff.id, r.inventory_id
-- 	from customer as c,
--     join rental as r
--     on c.customer_id = r.customer_id
--     group by c.first_name
   
   
-- select c.first_name, count(r.inventory_id) as rental_count
-- 	from customer as c
--     join rental as r
--     on c.customer_id = r.customer_id
--     group by c.first_name
--     order by rental_count desc
--     limit 10;
    
    
-- select *
-- 	from customer as c 
-- 	join rental as r
--     on c.customer_id = r.customer_id
--     where c.active = 0;
    
-- select c.first_name
-- 	from customer as c 
-- 	join rental as r
--     on c.customer_id = r.customer_id
    
    
-- select c.first_name, count(*) as rental_count
-- 	from customer as c
--     join rental as r
--     on c.customer_id = r.customer_id
--     group by c.first_name
    
-- which inventory no rental?
-- select *
-- from rental as r
-- join inventory as i
-- on r.inventory_id = i.inventory_id
-- join film as f
-- on i.film_id = f.film_id
-- group by 

-- solution
select count(*) as title_count, f.title
	from inventory i
    join rental r
    on r.inventory_id = i.inventory_id
    join film f
    on i.film_id = f.film_id
    group by f.title
    order by title_count desc;
    
