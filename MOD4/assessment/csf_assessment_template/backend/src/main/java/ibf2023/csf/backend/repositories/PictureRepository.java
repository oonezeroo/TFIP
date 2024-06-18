package ibf2023.csf.backend.repositories;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.TimeZone;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.amazonaws.services.s3.AmazonS3;

import ibf2023.csf.backend.models.Upload;

@Repository
public class PictureRepository {

	@Autowired
	private MongoTemplate template;

	@Autowired
	private AmazonS3 s3;

	private static final String collectionName = "travelpics";


	// TODO Task 4.2
	// You may change the method signature by adding parameters and/or the  return type
	// You may throw any exception 
	public void saveToMongo(String _id, String title, String comments, MultipartFile file, Long date) {

		String url= ("https://crudmongo.sgp1.cdn.digitaloceanspaces.com/").concat(_id);

		
		LocalDateTime ldt =
        LocalDateTime.ofInstant(Instant.ofEpochMilli(date), 
                                TimeZone.getDefault().toZoneId());  
		DateTimeFormatter dtf = DateTimeFormatter.ISO_DATE_TIME.ofPattern("MM");
		String convertedDate = ldt.format(dtf);
		

		Upload uploadData = new Upload(_id, title, comments, url, file.getSize(), convertedDate);

		// db.getCollection("travelpics").insertOne({_id: , title:, comments:, url:})
		template.insert(uploadData, collectionName);

	}


	public Long getTotalSizeByDate(){
		
		return null;
	}

}
