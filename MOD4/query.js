db.getCollection("movies").find({})
db.movies.aggregate([
    {$match: {Title: {$regex: /^.*en.*$/i }}},
    {$lookup: 
        {
            from: "reviews",
            foreignField: "movie_id",
            localField: "_id",
            as: "reviews"
            
        }
    }
])