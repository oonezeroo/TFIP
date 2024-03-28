package nus.edu.iss.day16;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import jakarta.json.Json;
import jakarta.json.JsonArray;
import jakarta.json.JsonArrayBuilder;
import jakarta.json.JsonObject;
import jakarta.json.JsonObjectBuilder;
import nus.edu.iss.day16.model.Address;
import nus.edu.iss.day16.model.Employee;
import nus.edu.iss.day16.model.Phone;

@SpringBootApplication
public class Day16Application implements CommandLineRunner { // cmdlinerunner to allow run other statement/thread in
																// this main file

	public static void main(String[] args) {
		SpringApplication.run(Day16Application.class, args);
	}

	// slide 7

	// rmb to implement cmdlinerunner in this class rmb to quick fix to be able to
	// write code below main method here
	@Override
	public void run(String... args) throws Exception {
		JsonObjectBuilder empBuilder = Json.createObjectBuilder();
		empBuilder.add("firstName", "Will").add("lastName", "Smith").add("salary", 20000);

		JsonObjectBuilder addressBuilder = Json.createObjectBuilder(); // so we need create object call address on redis
		addressBuilder.add("line1", "Yishun Town").add("line2", "Yishun Ave 1").add("postal", "780999");

		empBuilder.add("address", addressBuilder);

		JsonObjectBuilder phone1 = Json.createObjectBuilder();
		phone1.add("type", "mobile").add("number", "98778888"); // so we need create object call phone on redis
		JsonObjectBuilder phone2 = Json.createObjectBuilder();
		phone2.add("type", "mobile").add("number", "87879999");

		JsonArrayBuilder arrayBuilder = Json.createArrayBuilder();
		arrayBuilder.add(phone1).add(phone2);

		empBuilder.add("phones", arrayBuilder);

		jakarta.json.JsonObject employee = empBuilder.build(); // this jsonobj not employee obj, so need mapping

		System.out.println("JSON OBJ: " + employee + "\n");

		// RMB TO MAP / CAST JSON OBJECT BACK TO MODEL EMPLOYEE ENTITY
		Employee emp = new Employee();
		emp.setFirstName(employee.get("firstName").toString());
		emp.setLastName(employee.getString("lastName"));
		emp.setSalary(Long.parseLong(employee.get("salary").toString()));
		// emp.setSalary(employee.getInt("salary", 1000000)); but salary must be Interger in Employee class

		JsonObject addressObj = employee.getJsonObject("address");
		Address myAddress = new Address();
		myAddress.setLine1(addressObj.get("line1").toString());
		myAddress.setLine2(addressObj.get("line2").toString());
		myAddress.setPostal(addressObj.get("postal").toString());
		emp.setAddress(myAddress);

		// map json back to phone entity MUST BE ABLE TO GET JSOB OBJ and MAP BACK TO ENTITY ######
		JsonArray phones = employee.getJsonArray("phones");
		List<Phone> phoneList = new ArrayList<>();
		for (int i = 0; i < phones.size(); i++) {
			JsonObject obj = phones.getJsonObject(i);
			Phone phone = new Phone(obj.getString("type"), obj.getString("number")); //getString() can have 2 param, 2nd param can put default value which I can put empty
			phoneList.add(phone);

		}
		emp.setPhones(phoneList); // put it back phone list

		System.out.println("EMP ENTITY: " + emp.toString() +"\n");

	}

}
