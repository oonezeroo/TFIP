package day27.day27.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import com.mongodb.client.result.UpdateResult;

import day27.day27.Model.Person;

@Service
public class PersonService {
    
    @Autowired
    MongoTemplate mongoTemplate;

    public UpdateResult updatePerson(String conditionKey, String conditionValue, Person personRecord, String collectionName){ // 4 params here, use String... args | ("name", "Emily", "Persons") | args[0], args[1], args[2]
        Query query = new Query(Criteria.where(conditionKey).is(conditionValue));
		Update updateOps = new Update()
							.set("name", personRecord.getName())
                            .set("age", personRecord.getAge())
							.push("hobbie").each(personRecord.getHobbies());

		UpdateResult updateResult = mongoTemplate.upsert(query, updateOps, collectionName);

        return updateResult;
    }
}
