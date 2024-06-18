package routing_be.repo;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


@Repository
public class Repo {
    
    private JdbcTemplate template;

    public final static String query = """
        SELECT be.id, be.brewery_id , be.name, br.country 
        FROM beers be
        left join breweries br
        on be.brewery_id = br.id
        where be.name like ?
            """; 



}
