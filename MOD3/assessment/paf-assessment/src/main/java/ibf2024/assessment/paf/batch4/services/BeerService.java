package ibf2024.assessment.paf.batch4.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ibf2024.assessment.paf.batch4.models.Beer;
import ibf2024.assessment.paf.batch4.models.Brewery;
import ibf2024.assessment.paf.batch4.models.OrderDetail;
import ibf2024.assessment.paf.batch4.models.Style;
import ibf2024.assessment.paf.batch4.repositories.BeerRepository;
import ibf2024.assessment.paf.batch4.repositories.OrderRepository;

@Service
public class BeerService {

	@Autowired
	private BeerRepository beerRepository;

	@Autowired
	private OrderRepository orderRepository;

	public List<Style> getStyles(){
		return beerRepository.getStyles();
	}

	public List<Beer> getBeersByStyleId(String id){
		return beerRepository.getBreweriesByBeer(Integer.parseInt(id));
	}

	public Optional<Brewery> getBeersFromBrewery(String id){
		return beerRepository.getBeersFromBrewery(Integer.parseInt(id));
	}


	// DO NOT CHANGE THE METHOD'S NAME OR THE RETURN TYPE OF THIS METHOD
	public String placeOrder(OrderDetail od) {
		// TODO: Task 5 
		return orderRepository.placeOrder(od);
	}

}
