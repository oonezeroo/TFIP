db.getCollection("listings_and_reviews").find({})


// Day29 revision 
db.listings_and_reviews.find({})

// task 2
// db.listings_and_reviews.aggregate([
// {$match: {"address.country": /australia/i}},
// {$out: "listings"}
// ])

db.listings_and_reviews.aggregate([
    {$match: {"address.country": {$regex: "australia", $options: "i"}}},
    {$out: "listings"}
    ])

db.listings_and_reviews.drop()

db.listings.find({})


// task 3
db.listings.aggregate([
    {$project: {_id:0, reviews: 1}},
    {$unwind: "$reviews"},
    {$project:
        {
            _id: "$reviews._id",
            date: "$reviews.date",
            listing_id: "$reviews.listing_id",
            reviewer_id: "$reviews.reviewer_id",
            reviewer_name: {$replaceAll: {input: "$reviews.reviewer_name", find: ",", replacement: ""}},
            comments: {$replaceAll: {input: "$reviews.comments", find: "\n", replacement: ""}}
        }
    },
    {$project:
        {
            _id: 1, date: 1, listing_id: 1, reviewer_id: 1, reviewer_name: 1,
            comments: {$replaceAll: {input: "$comments", find: "\r", replacement: ""}}
        }
    },
    {$out: "reviews"}
    
])


// task 4
db.listings.find({})
db.listings.updateMany(
    {},
    {$unset: {reviews: ""}}
   
)


