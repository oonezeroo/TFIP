package ibf2023.csf.backend.repositories;

import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.PutObjectResult;

@Repository
public class ImageRepository {

	@Autowired
	private MongoTemplate template;

	@Autowired
	private AmazonS3 s3;

	// TODO Task 4.1
	// You may change the method signature by adding parameters and/or the return
	// type
	// You may throw any exception
	// IMPORTANT: Write the native mongo query in the comments above this method
	public void saveToS3(MultipartFile file, String id) throws IOException {

		Map<String, String> userData = new HashMap<>();

		userData.put("date", (new Date().toString()));
		userData.put("fileName", file.getOriginalFilename());

		ObjectMetadata metadata = new ObjectMetadata();
		metadata.setContentType(file.getContentType());
		metadata.setContentLength(file.getSize());
		metadata.setUserMetadata(userData);


		PutObjectRequest putRequest = new PutObjectRequest("webcam-images", "%s".formatted(id),
				file.getInputStream(), metadata);

		putRequest.withCannedAcl(CannedAccessControlList.PublicRead);

		PutObjectResult result = s3.putObject(putRequest);

		System.out.println("Image has been uploaded to S3: " + result);

		// s3.getUrl("webcam-images", id).toString();

	}

}
