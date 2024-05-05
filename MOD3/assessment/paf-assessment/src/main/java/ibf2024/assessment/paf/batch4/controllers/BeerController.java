package ibf2024.assessment.paf.batch4.controllers;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ibf2024.assessment.paf.batch4.models.Beer;
import ibf2024.assessment.paf.batch4.models.Brewery;
import ibf2024.assessment.paf.batch4.models.OrderDetail;
import ibf2024.assessment.paf.batch4.models.Orders;
import ibf2024.assessment.paf.batch4.models.Style;
import ibf2024.assessment.paf.batch4.services.BeerService;


@Controller
@RequestMapping
public class BeerController {
	@Autowired
	private BeerService beerService;

	// TODO Task 2 - view 0
	@GetMapping
	public String getStyles(Model model) {
		List<Style> styles = beerService.getStyles();
		model.addAttribute("styles", styles);
		return "view0";
	}

	// TODO Task 3 - view 1
	@GetMapping("/beer/style/{id}")
	public String getBeersByStyleID(@PathVariable String id, Model model) {
		List<Beer> beers = beerService.getBeersByStyleId(id);
		model.addAttribute("beers", beers);
		model.addAttribute("stylename", beers.getFirst().getStyleName());
		return "view1";
	}

	// TODO Task 4 - view 2
	@GetMapping("/brewery/{id}")
	public String getBeersByBrewery(@PathVariable String id, Model model) {
		Optional<Brewery> opt = beerService.getBeersFromBrewery(id);
		Brewery brewery = new Brewery();
		if (opt.isPresent()) {
			brewery = opt.get();
		}
		model.addAttribute("brewery", brewery);
		List<Beer> beers = brewery.getBeers();
		Beer breweryname = beers.getLast();
		model.addAttribute("breweryname", breweryname.getBreweryName());
		model.addAttribute("beerlist", brewery.getBeers());
		Orders orders = new Orders();
		model.addAttribute("orders", orders);
		return "view2";
	}

	// TODO Task 5 - view 2, place order
	@PostMapping("/placeorder")
	public String placeOrder(@RequestParam MultiValueMap<String, String> orders, Model model) {
		System.out.println(orders.toString() + "all data collected");
		List<String> quantities = orders.get("quantity");
		List<String> beerIds = orders.get("beerid");
		List<String> currentBreweryId = orders.get("breweryid");
		

		List<Orders> orderList = new LinkedList<>();
		for (int i = 0; i < quantities.size(); i++) {
			if (i < beerIds.size() && quantities.get(i) != null && !quantities.get(i).isEmpty()) {
				try {
					Integer quantity = Integer.parseInt(quantities.get(i));
            		Integer beerId = Integer.parseInt(beerIds.get(i));
					Orders order = new Orders();
					order.setBeerId(beerId);
					order.setQuantity(quantity);
					orderList.add(order);
				} catch (NumberFormatException e) {
					// Invalid number, skip this entry
				}
			}
		}
		System.out.println(orderList.toString());
		Integer breweryId = Integer.parseInt(currentBreweryId.getLast());
		OrderDetail od = new OrderDetail();
		od.setBreweryId(breweryId);
		od.setOrders(orderList);
		System.out.println(od.toString());
		beerService.placeOrder(od);
		return "view3";
	}

}
