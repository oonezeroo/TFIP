package ibf2024.assessment.paf.batch4.repositories;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;

import ibf2024.assessment.paf.batch4.models.OrderDetail;

@Repository
public class OrderRepository {
	@Autowired
	private MongoTemplate template;

	// TODO: Task 5

	public String placeOrder(OrderDetail od){
		Document doc = new Document().append("_id", od.getOrderId())
									.append("date", od.getDate())
									.append("brewery", od.getBreweryId())
									.append("orders", od.getOrders());
		Document results = template.save(doc, "orders");
		return results.toString();
	}

}
