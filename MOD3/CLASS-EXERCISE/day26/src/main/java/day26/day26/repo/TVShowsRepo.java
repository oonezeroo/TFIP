package day26.day26.repo;

import java.util.List;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import day26.day26.config.Constants;

@Repository
public class TVShowsRepo {
    @Autowired
    private MongoTemplate template;

    // Assessment need write
    // db.tvshowsfind({
    //    name: {$regex : 'name', $options: 'i'}
    //  genres: {$all: ['Drama', 'Thriller']}
    //      name: name
    //}).projection({ name: 1 , genres: 1 })
    //



    // public List<Document> findShowsByName(String name) {
    //     //create the filter
    //     Criteria criteria = Criteria.where(Constants.F_NAME)
    //         .regex(name, "i");
    //         // .is(name);

    //     //create the query with the filter
    //     Query query = Query.query(criteria)
    //         .with(Sort.by(Direction.DESC, Constants.F_NAME));
    //     query.fields().include(Constants.F_NAME, Constants.F_GENRES);

    //     // List<Document> results = template.find(query, Document.class, Constants.C_TVSHOWS);
    //     return template.find(query, Document.class, Constants.C_TVSHOWS);

    // }


    public  List<Document> findShowsByName(String name){
        // criteria is there where clause

        // create the filter
        Criteria criteria = Criteria.where(Constants.F_NAME).regex(name, "i").and(Constants.F_GENRES).all("Drama", "Thriller");
                                     
                                    //.regex(name, "i");
                                    // .is(name);

        // create query with filter
        Query query = Query.query(criteria)
        .with(Sort.by(Direction.DESC, Constants.F_NAME)) // dont put dir is ascending
        .limit(5);
        query.fields().include(Constants.F_NAME, Constants.F_GENRES);

        return template.find(query, Document.class, Constants.C_TVSHOWS);

       
    }

// db.tvshows.find({
//     lanaguage: { $regex: 'language', $options: 'i'}
// }).count()


    public long countShowsByLanguage(String lang){
        Criteria criteria = Criteria.where(Constants.F_LANGUAGE).regex(lang, "i");

        Query query = Query.query(criteria);

        return template.count(query, Constants.C_TVSHOWS);
    }



    // db.tvshows.disntct("type", {
    //     "rating.average": {$gte: 7}
    // })

        public List<String> getTypesByRating(float rating){
            Criteria criteria = Criteria.where(Constants.F_AVG_RATING).gte(rating);
            Query query = Query.query(criteria);

            return template.findDistinct(query, Constants.F_TYPE,  Constants.C_TVSHOWS, String.class);
        }
}
