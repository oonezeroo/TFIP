package day26.day26books.repo;

import java.util.List;


import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;


import day26.day26books.Constants;

@Repository
public class LibraryRepo {
    
   @Autowired
   private MongoTemplate template;


    //  db.books.find({
    //     title: { $regex: "Harry", $options: 'i' }
    // })

    public List<Document> getBooksByTitle(String name){
        // create filter
        Criteria criteria = Criteria.where(Constants.F_TITLE).regex(name, "i");


        Query query = Query.query(criteria).with(Sort.by(Constants.F_TITLE));

        return template.find(query, Document.class, Constants.C_BOOKS);

        
    }


    public List<Document> showBookByTitle(String id){
        // create filter
        Integer Intid = Integer.parseInt(id);
        Criteria criteria = Criteria.where(Constants.F_ID).is(Intid);


        Query query = Query.query(criteria);

        return template.find(query, Document.class, Constants.C_BOOKS);

        
    }
    
}
