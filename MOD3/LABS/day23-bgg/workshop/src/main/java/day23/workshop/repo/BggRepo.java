package day23.workshop.repo;

import java.util.LinkedList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Repository;

import day23.workshop.model.Bgg;

@Repository
public class BggRepo implements BggQueries{

    @Autowired
    private JdbcTemplate template;

    public List<Bgg> findByName(String search){
        List<Bgg> result = new LinkedList<>();
        final SqlRowSet rs = template.queryForRowSet(GET_GAMES_BY_NAME , "%" + search + "%");
        System.out.println(rs + "rsssss");

        while (rs.next()) {
            Bgg bgg = new Bgg();
            bgg.setName(rs.getString("name"));
            bgg.setNumberOfReviews(rs.getInt("number_of_reviews"));
            bgg.setAverageRating(rs.getDouble("average_rating"));
            result.add(bgg);
        }
        System.out.println(result.toString() + "ooooooooo");
        return result;
    }
    
}
