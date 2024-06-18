package ibf2023.csf.backend.controllers;

import java.io.IOException;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import com.mongodb.lang.Nullable;

import ibf2023.csf.backend.services.PictureService;
import jakarta.json.Json;

// You can add addtional methods and annotations to this controller. 
// You cannot remove any existing annotations or methods from UploadController
@Controller
@RequestMapping(path = "/api")
@CrossOrigin
public class UploadController {

	@Autowired
	private PictureService service;

	@Value("${spring.servlet.multipart.file-size-threshold}")
	private String threshold;

	// TODO Task 5.2
	// You may change the method signature by adding additional parameters and
	// annotations.
	// You cannot remove any any existing annotations and parameters from
	// postUpload()
	@PostMapping(path = "/image/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<String> postUpload(@RequestPart MultipartFile image, @RequestPart String title,
			@Nullable @RequestPart String comments, @RequestPart String date) {

		// generate _id
		ObjectId id = new ObjectId();
		String _id = id.toString();

		try {
			Boolean payload = service.save(title, comments, image, Long.parseLong(date), _id);

			if (payload == true) {
				String message = id + " of the document";
				System.out.println(message);
				return ResponseEntity.status(200).body(
						Json.createObjectBuilder().add("id", message).build().toString());
			} else {
				String message = ("The upload has exceeded your monthly upload quota of " + threshold);
				System.out.println(message);
				return ResponseEntity.status(413)
						.body(Json.createObjectBuilder().add("message", message).build().toString());
			}

		} catch (IOException e) {
			e.printStackTrace();
			return ResponseEntity.status(500).body(Json.createObjectBuilder().add("error", "error").build().toString());
		}
	}
}
