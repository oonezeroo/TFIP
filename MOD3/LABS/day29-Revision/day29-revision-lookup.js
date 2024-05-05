// day29 class practice

db.getCollection("comments").find({})

db.comments.find({})
db.games.find({})



db.games.aggregate([
   
    {$lookup: {
        from: 'comments',
        foreignField: 'gid',
        localField: 'gid',
        pipeline: [{$limit: 5}, {$sort: {rating: -1}}],
        as: 'comments'
    }},
    {$sort: {ranking: -1}},
    {$project: {_id: 0, _id: "$gid", name: 1, year: 1, ranking: 1, users_rated: 1, url: 1, image: 1, comments: 1}}
])
