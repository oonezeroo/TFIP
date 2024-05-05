// === Day 26 ===


// Go to db
// use shows

// find all doc in collection
db.tvshows.find({})

// find doc in English ;anguage and Running status
db.tvshows.find({
    language: 'English',
    status: 'Running'
    })

// find doc with name containing 'battle' case insensitive and status 'end'
db.tvshows.find({

   name: {
       $regex: 'battle',
       $options: 'i'
   },
   status: {
       $regex: 'end', $options: 'i'
   }
    
    })


// find doc runtime gte 30, status with 'end'
db.tvshows.find({
    runtime: {
        $gte :30
    },
    status: {
        $regex: 'end', $options: 'i'
        }
    })


// ID is not a string, must write ObjectId('id numbers here...')
db.tvshows.find({
     _id: ObjectId('6621d2551e0fbb6e546ef250')
    })
    

// find rating abg gte 5 and lte 7, if not have to write $and for multi same fields
 db.tvshows.find({
     "rating.average": {$gte: 5.0, $lte: 7.0 }   
    })
    
// does same as whats above    
 db.tvshows.find({
  $and: [ 
//    $or: [
    {"rating.average": {$gte: 5.0}},
    {"rating.average": {$lte: 7.0}},    
    ] 
    })
    
// $all used on querying arr
db.tvshows.find({
     genres: {
         $all: ['Drama', 'Thriller']
         },
     "schedule.days": {$in: ['Friday'] },
     "rating.average": {$gte: 7.0},
     awards: {$exists: false}
    })
    


// find the distinct status
db.tvshows.distinct('status')

    
// find count of average rating gte than 5
db.tvshows.find({
        "rating.average": {$gte: 5}
    }).count()
    
// count all doc
db.tvshows.find({}).itcount()
    
 // limit   
db.tvshows.find({}).limit(10)
    
// offset 10, limit 10
db.tvshows.find({}).skip(10).limit(10)
    
// find doc with avg rating gte 7
// project only name, genres exclude _id
// sort by avg rating desc order
// limit 10 results only    
db.tvshows.find({ "rating.average": {$gte: 7.0} })
    .projection({ name: 1, genres: 1, _id: 0 })
    .sort({ "rating.average": -1 })
    .limit(10)
         
// find distincy type of those avg rating gte 7
db.tvshows.distinct("type", {
        "rating.average": {$gte: 7}
    })
    
// user library

// book title containing "harry" case insensitive
db.books.find({
        title: { $regex: "Harry", $options: 'i' }
    })

        
        
    
  