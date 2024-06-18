package ibf2024.assessment.paf.batch4.repositories;

public class BeerQueries {
    public static final String SQL_SELECT_STYLE_COUNT = """
            select s.id, s.style_name, count(*) as beer_count 
            from beers b 
            left join styles s 
            on b.style_id = s.id 
            where s.style_name is not null 
            group by s.style_name, s.id order by beer_count desc, s.style_name asc;
                """;

    public static final String SQL_SELECT_BEERS_BY_STYLEID = """
            select s.style_name, b.id beer_id, b.name beer_name, b.descript beer_description, bw.id brewery_id, bw.name brewery_name
            from breweries bw right join beers b
            on b.brewery_id = bw.id
            left join styles s
            on s.id = b.style_id
            where s.id = ?
            order by beer_name asc;
                    """;

    public static final String SQL_GET_BEERS_BY_BREWERY_ID = """
            select s.style_name, b.id beer_id, b.name beer_name, b.descript beer_description, bw.id brewery_id, bw.name brewery_name, bw.address1, bw.address2, bw.city, bw.phone, bw.website, bw.descript brewery_description
            from breweries bw right join beers b
            on b.brewery_id = bw.id
            left join styles s
            on s.id = b.style_id
            where bw.id = ?
            order by beer_name asc;
                    """;
}
