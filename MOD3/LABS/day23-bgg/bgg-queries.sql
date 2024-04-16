DESCRIBE game;

DESCRIBE comment;

select *
	from game g
    join comment c
    on g.gid = c.gid;
    
-- count is 70000
    
select g.name, count(c.c_text) as number_of_reviews, avg(c.rating) as average_rating 
	from game g
    join comment c
    on g.gid = c.gid
    where g.name like '%Concept%' 
    group by g.name;
    
    
    
      select g.name, count(c.c_text) as number_of_reviews, avg(c.rating) as average_rating 
            from game g
            join comment c
            on g.gid = c.gid
            where g.name like 'Concept'
            group by g.name
            order by average_rating
    

    

    
   