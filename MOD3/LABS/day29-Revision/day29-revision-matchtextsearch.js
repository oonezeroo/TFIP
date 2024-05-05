// DAY 29 REVISION

db.getCollection("comments").findOne({})

// create an index for c_text
db.comments.createIndex(
    {c_text: "text"}
)

// find doc that matches any of these words
db.comments.find(
    { $text: {
        $search: "-love hate" // - means find those without love
    }},
    
    {score: {
            $meta: "textScore"
        }
}).sort({score: 1})



db.comments.aggregate([
    {
        $match: {$text: { $search: "-love hate"}}
        
    },
    { $sort: { score: { $meta: "textScore" } } },
    {
        $limit: 10
    }
])



db.comments.find({ 
    $text: {$search: "enjoy family"}
    },
    {_score: {$meta: "textScore"}, _id: 1, rating:1, },
    
    ).sort({_score: {$meta: "textScore"}})
    //.projection({user:1, rating: 1, _score: {$meta: "textScore"}})    

    
    
 db.comments.find({ 
    $text: {$search: "enjoy family"}
    },
    {_id: 1, rating: 1},
    
    )