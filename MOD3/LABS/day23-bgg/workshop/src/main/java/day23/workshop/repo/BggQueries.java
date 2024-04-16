package day23.workshop.repo;

public interface BggQueries {
    
    public static final String GET_GAMES_BY_NAME = """
            select g.name, count(c.c_text) as number_of_reviews, avg(c.rating) as average_rating 
            from game g
            join comment c
            on g.gid = c.gid
            where g.name like ?
            group by g.name
            order by average_rating
            """;
    
} 