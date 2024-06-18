package ibf2023.csf.day35.backend.controllers;

import java.util.List;
import java.util.stream.Collectors;

import org.bson.Document;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import ibf2023.csf.day35.backend.repositories.GamesRepository;
import jakarta.json.Json;
import jakarta.json.JsonArray;
import jakarta.json.JsonArrayBuilder;
import jakarta.json.JsonObject;
import jakarta.json.JsonObjectBuilder;

@Controller
@RequestMapping(path="/api", produces = MediaType.APPLICATION_JSON_VALUE)
@CrossOrigin
public class GamesController {

	@Autowired
	private GamesRepository gamesRepo;

	@GetMapping(path="/search")
	@ResponseBody
	public ResponseEntity<String> search(@RequestParam String q) {
		JsonArrayBuilder arrBuilder = Json.createArrayBuilder();
		gamesRepo.findGamesByName(q).stream()
			.map(g -> Json.createObjectBuilder()
					.add("gameId", g.gameId())
					.add("name", g.name())
					.build())
			.forEach(j -> {
				arrBuilder.add(j);
			});
		return ResponseEntity.ok(arrBuilder.build().toString());
	}

	@GetMapping(path="/game/{id}")
	@ResponseBody
	public ResponseEntity<String> viewComment(@PathVariable String id){
		Integer gid = Integer.parseInt(id);
		List<Document> gameDocuments = gamesRepo.getGameWithReviews(gid);

		Document bson = gameDocuments.get(0);
		
		JsonArray array = Json.createArrayBuilder(bson.getList("comments", Document.class)
																							.stream()
																							.map(c -> c.getString("c_text"))
																							.collect(Collectors.toList()))
										.build();
		JsonObject json = Json.createObjectBuilder()
									    .add("name", bson.getString("name"))
										.add("year", bson.getInteger("year"))
										.add("url", bson.getString("url"))
										.add("image", bson.getString("image"))
										.add("ratings", bson.getInteger("users_rated"))
										.add("ranking", bson.getInteger("ranking"))
										.add("comments", array)
										.build();
		

		return ResponseEntity.ok(json.toString());

	}
}
