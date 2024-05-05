package ibf2024.assessment.paf.batch4.repositories;


import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Repository;

import ibf2024.assessment.paf.batch4.models.Beer;
import ibf2024.assessment.paf.batch4.models.Brewery;
import ibf2024.assessment.paf.batch4.models.Style;

import static ibf2024.assessment.paf.batch4.repositories.BeerQueries.*;

@Repository
public class BeerRepository {

	@Autowired
	private JdbcTemplate jdbcTemplate;


	// DO NOT CHANGE THE SIGNATURE OF THIS METHOD
	public List<Style> getStyles() {
		// TODO: Task 2
		List<Style> styles = new LinkedList<>();
		SqlRowSet rs = jdbcTemplate.queryForRowSet(SQL_SELECT_STYLE_COUNT);
		while (rs.next()) {
			styles.add(Style.toStyleObject(rs));
		}
		
		return styles;
	}
		
	// DO NOT CHANGE THE METHOD'S NAME OR THE RETURN TYPE OF THIS METHOD
	public List<Beer> getBreweriesByBeer(Integer id) {
		// TODO: Task 3
		List<Beer> beers = new LinkedList<>();
		SqlRowSet rs = jdbcTemplate.queryForRowSet(SQL_SELECT_BEERS_BY_STYLEID, id);

		while (rs.next()) {
			beers.add(Beer.toBeerObject(rs));
		}
		return beers;
	}

	// DO NOT CHANGE THE METHOD'S NAME OR THE RETURN TYPE OF THIS METHOD
	public Optional<Brewery> getBeersFromBrewery(Integer id) {
		// TODO: Task 4
		SqlRowSet rs = jdbcTemplate.queryForRowSet(SQL_GET_BEERS_BY_BREWERY_ID, id);
		
		List<Beer> beers = new LinkedList<>();
		List<Brewery> brewerylist = new LinkedList<>();
		while (rs.next()) {
			beers.add(Beer.toBeerObject(rs));
			brewerylist.add(Brewery.toBreweryObject(rs));
		}
		Brewery brewery = brewerylist.getFirst();
		brewery.setBeers(beers);
		
		
		return Optional.of(brewery);
	}
}
