package nus.edu.iss.practicetest;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;

import jakarta.json.Json;
import jakarta.json.JsonArray;
import jakarta.json.JsonObject;
import jakarta.json.JsonObjectBuilder;
import jakarta.json.JsonReader;
import jakarta.json.JsonValue;
import nus.edu.iss.practicetest.utils.Util;


@SpringBootApplication
public class PracticeTestApplication implements CommandLineRunner{

	@Autowired
	@Qualifier(Util.REDIS_ONE)
	RedisTemplate<String, String> template;
	HashOperations<String, String, String> hashOps;


	public static void main(String[] args) {
		SpringApplication.run(PracticeTestApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		
		// String filePathName = "src/main/resources/todos.txt";
		Resource resource = new ClassPathResource("todos.txt");
		InputStream inputStream = resource.getInputStream();
		BufferedReader br = new BufferedReader(new InputStreamReader(inputStream));
		StringBuilder strbuilder = new StringBuilder();
		String line = "";
		while ((line = br.readLine()) != null) {
			strbuilder.append(line);
		}
		br.close();

		// clean up the json txt file data
		String jsonFile = strbuilder.toString().replaceAll("[“”]", "\"").replace((char) 160, ' ');
		System.out.println(jsonFile);

		// read using jsonarray put into hashmap ready to save to redis
		JsonReader reader = Json.createReader(new StringReader(jsonFile));
		JsonArray jsonArray = reader.readArray();

		// Map<String, String> dataAsMap = new HashMap<>();
		// for (JsonValue jsonValue : jsonArray) {
		// 	JsonObject jsonObject = (JsonObject) jsonValue;
		// 	String idAsKey = jsonObject.getString("id");
		// 	dataAsMap.put(idAsKey, jsonObject.toString());
		// }
		// System.out.println("\ndata as map: ==============\n" + dataAsMap.toString());

		// save to redis
		// hashOps = template.opsForHash();
		// for (Map.Entry<String, String> data : dataAsMap.entrySet()) {
		// 	String key = data.getKey();
		// 	String value = data.getValue();
		// 	hashOps.putIfAbsent(Util.DATABASE_KEY_HASH, key, value);
		// }


		// ========================= convert the dates in jsonobject to epoch value, save json string to redis
		Map<String, String> jsondataAsMap = new HashMap<>();
		for (JsonValue jsonValue : jsonArray) {
			JsonObject jsonObject = (JsonObject) jsonValue;
			JsonObjectBuilder builder = Json.createObjectBuilder(jsonObject);
			for (String key : jsonObject.keySet()) {
				
				JsonValue value = jsonObject.get(key);
			
				if (key.equals("due_date") || key.equals("created_at") || key.equals("updated_at")) {
					String updatedValue = convertToEpoch(value.toString());
					builder.add(key, updatedValue);
				} 
			}
			JsonObject updatedJsonObject = builder.build();
			String idAsKey = jsonObject.getString("id");
			jsondataAsMap.put(idAsKey,updatedJsonObject.toString());
		}
		// System.out.println("json mappppppp: \n\n" + jsondataAsMap.toString());

		hashOps = template.opsForHash();
		for (Map.Entry<String, String> data : jsondataAsMap.entrySet()) {
			String key = data.getKey();
			String value = data.getValue();
			hashOps.putIfAbsent(Util.DATABASE_KEY_HASHJSON, key, value);
		}

	

	}

		// ========================== jsonObjects to maps, convert dates to epoch, save map string in redis
		
		// Map<String, Map<String, String>> allEntries = new HashMap<>();
		
		// for (JsonValue jsonValue : jsonArray) {
		// 	JsonObject jsonObject = (JsonObject) jsonValue;
		// 	Map<String, String> oneEntry = new HashMap<>();
		// 	jsonObject.forEach((key, value) -> oneEntry.put(key, value.toString().replaceAll("\"", "")));
		// 	String idAsKey = jsonObject.getString("id");
		// 	allEntries.put(idAsKey, oneEntry);
		// }

		

		// for (Map.Entry<String, Map<String, String>> eachEntry : allEntries.entrySet()) {
		// 	Map<String, String> innermap = eachEntry.getValue();
			
		// 		System.out.println("\njsondateeeeeee: " + innermap.get("due_date"));
			
		// 	innermap.computeIfPresent("due_date", (key, val) -> {
		// 		try {
		// 			return convertToEpoch(val);
		// 		} catch (ParseException e) {
		// 			e.printStackTrace();
		// 			return null;
		// 		}
		// 	});

		// 	innermap.computeIfPresent("created_at", (key, val) -> {
		// 		try {
		// 			return convertToEpoch(val);
		// 		} catch (ParseException e) {
		// 			e.printStackTrace();
		// 			return null;
		// 		}
		// 	});

		// 	innermap.computeIfPresent("updated_at", (key, val) -> {
		// 		try {
		// 			return convertToEpoch(val);
		// 		} catch (ParseException e) {
		// 			e.printStackTrace();
		// 			return null;
		// 		}
		// 	});


		// }


		// System.out.println("\n allentriesssssssss: \n" + allEntries.toString());

		// hashOps = template.opsForHash();
		// for (Map.Entry<String, Map<String, String>> data : allEntries.entrySet()) {
		// 	String key = data.getKey();
		// 	String value = data.getValue().toString();
		// 	hashOps.putIfAbsent(Util.DATABASE_KEY_HASHUPDATED, key, value);
		// }


		//==========================================================

		// List<String> dataAsList = new LinkedList<>();
		// for (JsonValue jsonValue : jsonArray) {
		// 	dataAsList.add(jsonValue.toString());
		// }
		// template.opsForList().leftPushAll(Util.DATABASE_KEY_LIST, dataAsList);

			


		public static String convertToEpoch(String val) throws ParseException{
			SimpleDateFormat formatter = new SimpleDateFormat("EEE, MM/dd/yyyy");
			Date date = formatter.parse(val.replaceAll("\"", ""));
			long millis = date.getTime();
			return Long.toString(millis);
		}

	}