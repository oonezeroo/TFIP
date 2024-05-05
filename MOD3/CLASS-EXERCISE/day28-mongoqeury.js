// Day 28


db.getCollection("games").find({})

// use paf

db.games.find({})

// day 28 slide 7

// match only, SINGLE stage
db.movies.aggregate([
    {$match: {Rated: "PG"}},
])


// match and project what fields we want, 2 STAGES HERE!!!
db.movies.aggregate([
    {$match: {Rated: "PG"}},
    {$project: {_id: 0, Title: 1, Year: 1, Rated: 1, Released: 1}}
    
])

// mtach, project and group, MULTI STAGES
db.movies.aggregate([
    {$group: {_id: "$Rated", count: {$sum: 1}, titles: {$push: "$Title"}}},
    {$sort: {count : -1, _id: -1}}, // desc
    {$out: "moviesingroups"} // export collection
])

db.movies.find({})

// day28 slide 17 project
db.movies.aggregate([{
    $project: {
        _id: 1, Title: 1,
        Summary: "$Plot", // like an alias
        Winning: "$Awards"
    }
},
{$sort: {Title: 1, summary: 1}}
])


// day28 slide 20 project and concat
db.movies.aggregate([
{
    $project: {
        _id: 1, 
        Title: {
            $concat: ["$Title", "(", "$Rated", ")"]
        },
        Summary: "$Plot"
         
    }
},
{$sort: {Title: 1, summary: 1}
}
])



// day28 slide 25

db.inventory.find({})

// unwind the instock arr and make into a set for each elem
db.inventory.aggregate([{
    $unwind: "$instock"
}])


db.movies.find({})

db.movies.aggregate([{
    $unwind: "$Genre"
}])

// day28 slide26
db.movies.aggregate([

    {$unwind: "$Genre"},
    {
        $group:
        {_id: "$Genre", Titles: {$push: "$Title"}, Titles_count: {$sum: 1}}
        
    },
    {$sort: {Title_count: -1}},
    {$out: "unwind"}

])


db.movies.find({})

// group doc with boundaries in buckets
db.movies.aggregate([
{
    $unwind: "$Genre"
},
{
    $bucket: {
        groupBy: "$Genre",
        boundaries: ["Adventure", "Drama", "Fantasy", "Horror", "Sci-Fi"],  
          default: "Unknown",  
        output: {
            count: {$sum: 1},
            Titles: {$push: {$concat: ["$Title","(","$Rated",")"]}}
        }
    }
},
//{
//    $unwind: "$Titles"
//},
{
    $sort: {Titles: -1}
},
// cannot output because it's not a unique set of documents

])



// day28 slide 38
// use paf

db.movies.find({})
db.reviews.find({})


// combine docs, reference embedded doc
db.movies.aggregate([
{
  $match: {Rated: "PG"}  
},
{
    $lookup: {
        from: "reviews",
        foreignField: "movie_id",
        localField: "_id",
        as: "Reviews"
        
    }
},
{
    $project: {_id: 1, Title: 1, Year: 1, Rated: 1, Genre: 1, Reviews: 1}
},
{
    $unwind: "$Reviews"
},
{
    $sort: {Title: 1}
}


])



// convert data type
db.movies.aggregate([{
    $set: {
        Year: {$toInt: "$Year"},
        Response: {$toBool: "$Response"}
    }
}])


db.movies.find({})
// convert year from string to int, convert response string to boolean
db.movies.aggregate([{
    $project: {
        _id: 1,
        title: { $concat: ["$Title", " - ", "$Rated"] },
        Released: 1,
        year: {
            $convert: {
                input: "$Year",
                to: "int"
            }
        },
        response: {
             $convert: {
                input: "$Response",
                to: "bool"
            }
        },
        date: ISODate()
    }
},
{
    $sort: { title: 1}
}])




db.movies.aggregate([{
    $project: {
        _id: 1,
        title: { $concat: ["$Title", " - ", "$Rated"] },
        Released: 1,
        Screened: {
            $dateFromString: {
                dateString: "$Released",
                format: "%d %b %Y",
                onError: ""
            }
        },
        year: {
            $convert: {
                input: "$Year",
                to: "int"
            }
        },
        response: {
             $convert: {
                input: "$Response",
                to: "bool"
            }
        },
        date: ISODate()
    }
},
{
    $sort: { title: 1}
}])


