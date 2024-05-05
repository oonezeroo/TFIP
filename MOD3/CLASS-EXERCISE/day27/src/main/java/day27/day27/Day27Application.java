package day27.day27;

import java.util.Arrays;
import java.util.List;

import org.bson.Document;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.mongodb.MongoExpression;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationExpression;
import org.springframework.data.mongodb.core.aggregation.AggregationOperation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.aggregation.BucketOperation;
import org.springframework.data.mongodb.core.aggregation.BucketOperation.BucketOperationOutputBuilder;
import org.springframework.data.mongodb.core.aggregation.GroupOperation;
import org.springframework.data.mongodb.core.aggregation.LookupOperation;
import org.springframework.data.mongodb.core.aggregation.MatchOperation;
import org.springframework.data.mongodb.core.aggregation.ProjectionOperation;
import org.springframework.data.mongodb.core.aggregation.ProjectionOperation.ProjectionOperationBuilder;
import org.springframework.data.mongodb.core.aggregation.SortOperation;
import org.springframework.data.mongodb.core.aggregation.StringOperators;
import org.springframework.data.mongodb.core.aggregation.UnwindOperation;
import org.springframework.data.mongodb.core.index.IndexOperations;
import org.springframework.data.mongodb.core.index.TextIndexDefinition;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.TextCriteria;
import org.springframework.data.mongodb.core.query.TextQuery;
import org.springframework.data.mongodb.core.query.Update;

import com.mongodb.client.result.UpdateResult;


import day27.day27.Model.Person;
import day27.day27.Repo.PersonRepo;

@SpringBootApplication
public class Day27Application implements CommandLineRunner{

	@Autowired
	PersonRepo personRepo;

	@Autowired
	MongoTemplate mongoTemplate;

	public static void main(String[] args) {
		SpringApplication.run(Day27Application.class, args);

		
		
	}

	@Override
	public void run(String... args) throws Exception {
		
		// Person newPerson01 = new Person("Ze Jian", 25, "M", Arrays.asList("Coding", "Drinking", "Sknorkeling"));
		// Person newPerson02 = new Person("Phania", 22, "F", Arrays.asList("Coding", "Gyming", "Running"));
		// Person newPerson03 = new Person("Joey", 18, "F", Arrays.asList("Bouldering", "Cycling", "Travelling"));

		// personRepo.savePerson(newPerson01);
		// personRepo.savePerson(newPerson02);
		// personRepo.savePerson(newPerson03);

		// // ObjectId objKet = new ObjectId("xxx");

		// Query query = new Query(Criteria.where("name").is("Joey"));
		// Update updateOps = new Update()
		// 					.set("name", "Bibi Yong")
		// 					.push("hobbie").each(List.of("mvoies", "prawning").toArray());

		// UpdateResult updateResult = mongoTemplate.upsert(query, updateOps, "persons");

		// System.out.println("SLide 13 result: " + updateResult.getModifiedCount());

		// day27 slide 19

		
		// TextCriteria textCriteria = TextCriteria.forDefaultLanguage().matchingPhrase("Nicole").caseSensitive(false);
		// TextQuery textQuery = TextQuery.queryText(textCriteria);
		// List<Document> results = mongoTemplate.find(textQuery, Document.class, "persons");


		// System.out.println("Day 27 Slide 19 result: " + results.toString());

		// day 28 slide 9 matching SINGLE STAGE

		//   MatchOperation matchOperation = Aggregation.match(Criteria.where("Rated").is("PG"));
		//   Aggregation pipeline = Aggregation.newAggregation(matchOperation);
		//   AggregationResults<Document> results = mongoTemplate.aggregate(pipeline, "movies", Document.class);
		//   List<Document> docResult= results.getMappedResults();
		//   System.out.println("Aggregated result: " + docResult.toString());

		// day 28 slide 11 match and project 2 STAGES

		  MatchOperation matchOperation = Aggregation.match(Criteria.where("Rated").is("PG"));
		  ProjectionOperation projectionOperation = Aggregation.project("Title", "Year", "Rated", "Released").andExclude("_id");
		  Aggregation pipeline = Aggregation.newAggregation(matchOperation, projectionOperation);
		  AggregationResults<Document> results = mongoTemplate.aggregate(pipeline, "movies", Document.class);
		  List<Document> docResult= results.getMappedResults();
		  System.out.println("Aggregated result:::::::::::: " + docResult.toString() + "\n\n");

		  // day28 slide 15
		  GroupOperation groupOperation = Aggregation.group("Rated").count().as("countA").push("Title").as("titles");
		  SortOperation sortOperation = Aggregation.sort(Sort.by(Direction.ASC, "countA"));
		  Aggregation pipelineSlide15 = Aggregation.newAggregation(groupOperation, sortOperation);
		  AggregationResults<Document> groupResult = mongoTemplate.aggregate(pipelineSlide15, "movies", Document.class);
		  List<Document> result = groupResult.getMappedResults();
		  System.out.println("GROUP RESULT:::::" + result + "\n\n");

		  // day28 slide 17
		  ProjectionOperation projectMovieSummary = Aggregation.project("_id", "Title").and("Plot").as("Summary").and("Awards").as("Winning");
		  SortOperation sortByTitle = Aggregation.sort(Sort.by(Direction.ASC, "Title"));
		  Aggregation pipelineSummary = Aggregation.newAggregation(projectMovieSummary, sortByTitle);
		  AggregationResults<Document> projectNSort = mongoTemplate.aggregate(pipelineSummary, "movies", Document.class);
		  List<Document> finalResult = projectNSort.getMappedResults();
		  System.out.println("PROJECT AND SORT:::::" + finalResult + "\n\n");

		 // day28 slide 21
		//  ProjectionOperationBuilder concatProject = Aggregation.project("_id", "Title").and("Plot").as("Summary").and(StringOperators.Concat.valueOf("Title").concat("(").concatValueOf("Rate").concat(")"));
		 
		 // day28 slide 23
		 ProjectionOperation concatProject = Aggregation.project("_id", "Title").and("Plot").as("Summary").and(AggregationExpression.from(MongoExpression.create("""
				$concat: ["$Title", "(", "$Rated", ")"]
				"""))).as("Title");
		 
		 SortOperation sortByTitle2 = Aggregation.sort(Sort.by(Direction.ASC, "Title"));
		 Aggregation pipelineConcat = Aggregation.newAggregation(concatProject, sortByTitle2);
		 AggregationResults<Document> concatSort = mongoTemplate.aggregate(pipelineConcat, "movies", Document.class);
		  List<Document> concatResult = concatSort.getMappedResults();
		  System.out.println("CONCAT PROJECT AND SORT AND MONGO EXPRESS:::::" + concatResult + "\n\n");

		  // day28 slide 17
		  AggregationOperation aggregationOperation = Aggregation.unwind("Genre");
		  GroupOperation groupOperation17 = Aggregation.group("Genre").push("Title").as("Titles").count().as("Titles_Count");
		  ProjectionOperation projectionOperation17 = Aggregation.project("_id", "Titles", "Titles_Count");
		  SortOperation sortOperation17 = Aggregation.sort(Sort.by(Direction.ASC, "Titles_Count"));
		  Aggregation pipeline17 = Aggregation.newAggregation(aggregationOperation, groupOperation17, projectionOperation17, sortOperation17);
		  AggregationResults<Document> result17 = mongoTemplate.aggregate(pipeline17, "movies", Document.class);
		  List<Document> result17List = concatSort.getMappedResults();
		  System.out.println("UNWIND:::::" + result17List + "\n\n");

			// day 28 slide 34
		  UnwindOperation unwindOperation = Aggregation.unwind("Genre");
		  BucketOperation bucketOperation = Aggregation.bucket("Genre").withBoundaries("Adventure", "Drama", "Fantasy", "Horror", "Sci-Fi").withDefaultBucket("Unknown").andOutputCount().as("Count").andOutput(StringOperators.Concat.valueOf("Title").concat("(").concatValueOf("Rated").concat(")")).push().as("Titles");
		  SortOperation sortOperation34 = Aggregation.sort(Sort.by(Direction.DESC, "Titles"));
		  Aggregation pipeline34 = Aggregation.newAggregation(unwindOperation, bucketOperation, sortOperation34);
		  AggregationResults<Document> result34 = mongoTemplate.aggregate(pipeline34, "movies", Document.class);
		  List<Document> result34List = result34.getMappedResults();
		  System.out.println("BUCKET:::::" + result34List + "\n\n");

		// day 28 slide 39
		MatchOperation matchOperation39 = Aggregation.match(Criteria.where("Rated").is("PG"));
		LookupOperation lookupOperation = Aggregation.lookup("reviews", "movie_id", "_id", "Reviews");
		ProjectionOperation projectionOperation39 = Aggregation.project("_id", "Title", "Year", "Rated", "Genre", "Reviews");
		UnwindOperation unwindOperation39 = Aggregation.unwind("Reviews");
		SortOperation sortOperation39 = Aggregation.sort(Sort.by(Direction.ASC, "Title"));
		Aggregation pipeline39 = Aggregation.newAggregation(matchOperation39, lookupOperation, projectionOperation39, unwindOperation39, sortOperation39);
		  AggregationResults<Document> result39 = mongoTemplate.aggregate(pipeline39, "movies", Document.class);
		  List<Document> result39List = result39.getMappedResults();
		  System.out.println("EMBEDDED:::::" + result39List + "\n\n");
	}


}
