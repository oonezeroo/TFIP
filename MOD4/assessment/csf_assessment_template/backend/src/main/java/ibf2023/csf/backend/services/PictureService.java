package ibf2023.csf.backend.services;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

import org.bson.Document;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.aggregation.GroupOperation;
import org.springframework.data.mongodb.core.aggregation.MatchOperation;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import ibf2023.csf.backend.repositories.ImageRepository;
import ibf2023.csf.backend.repositories.PictureRepository;

@Service
public class PictureService {

	@Autowired
	private ImageRepository imgRepo;

	@Autowired
	private PictureRepository picRepo;

	@Autowired
	private MongoTemplate template;

	@Value("${spring.servlet.multipart.file-size-threshold}")
	private String threshold;

	// TODO Task 5.1
	// You may change the method signature by adding parameters and/or the return
	// type
	// You may throw any exception
	public Boolean save(String title, String comments, MultipartFile image, Long date, String _id) throws IOException {

	
		/*
		 * db.getCollection("travelpics").aggregate(
		 * [
		 * {
		 * "$match": {
		 * "date": "CURRENT MONTH"
		 * }
		 * },
		 * {
		 * "$group": {
		 * "_id": null,
		 * "totalSize": {
		 * "$sum": "$size"
		 * }
		 * }
		 * }
		 * ]
		 * )
		 */

		Calendar cal = Calendar.getInstance();
		MatchOperation match = Aggregation
				.match(Criteria.where("date").is(new SimpleDateFormat("MM").format(cal.getTime()))); // get curr mth
		GroupOperation group = Aggregation.group().sum("size").as("totalSize");
		Aggregation pipeline = Aggregation.newAggregation(match, group);
		AggregationResults<Document> aggregation = template.aggregate(pipeline, "travelpics", Document.class);
		List<Document> result = aggregation.getMappedResults();
		Document sizeResult = result.getFirst();
		Long mongoTotalSizeBytes = (Long) sizeResult.get("totalSize");
		System.out.println(mongoTotalSizeBytes + "inbytes");
		Long mongoTotalSizeMB = mongoTotalSizeBytes / 1048576;


		// get db size threshold
		String numbersOnly = threshold.replaceAll("[^0-9]", "");
		Long maxSize = Long.parseLong(numbersOnly);

	


		
		if (mongoTotalSizeMB <= maxSize) {
			imgRepo.saveToS3(image, _id);
			picRepo.saveToMongo(_id, title, comments, image, date);
			return true;
		}

		return false;

	}
}
