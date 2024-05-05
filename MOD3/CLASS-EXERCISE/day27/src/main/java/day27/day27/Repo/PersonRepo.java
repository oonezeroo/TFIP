package day27.day27.Repo;

import java.util.List;

import org.bson.Document;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.aggregation.MatchOperation;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

import org.springframework.stereotype.Repository;

import com.mongodb.client.result.UpdateResult;

import day27.day27.Model.Person;

@Repository
public class PersonRepo {

    // if dont autowrite we need constructor
    private final MongoTemplate mongoTemplate;

    // constructor
    public PersonRepo(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    // day27 slide 3
    // db.persons.insert({
    // _id: 1, name: "Pang Ching Kuang",
    // age: 18,
    // gender: "M",
    // hobbies: ["sleep", "coding"]
    // })

    public Person insertPerson(Person person) {
        Person insertedPerson = mongoTemplate.insert(person);
        return insertedPerson;
    }

    public Person savePerson(Person person) {
        Person savedPerson = mongoTemplate.save(person);
        return savedPerson;

    }

    public List<Person> findAll() {
        return mongoTemplate.findAll(Person.class); // auto map
    }

    public void deletePerson(Person person) {
        mongoTemplate.remove(person);
    }

    public Person updatePerson(Person person) {
        Person updatedPerson = mongoTemplate.save(person);
        return updatedPerson;
    }

    // day 27 slide 7&11
    public void findAndUpdate(ObjectId objId, Person person) {
        Query query = Query.query(Criteria.where("_id").is(objId));

        // db.persons.updateOne(
        // {_id: ObjectId:("xxxxxx")}, // criteria
        // {$set: {name:"Darrylly"}, $inc: {age:1} } // what I wanna set
        // )

        Update updateOperation = new Update().set("name", person.getName()).inc("age", 1);

        UpdateResult result = mongoTemplate.updateMulti(query, updateOperation, "persons");

        System.out.printf("Document updated: %d\n", result.wasAcknowledged());

      
    }

}
