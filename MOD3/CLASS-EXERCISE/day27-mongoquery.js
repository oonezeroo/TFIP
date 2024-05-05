// Day 27

// get collection from dbname
db.getCollection("persons").find({})


// delete 1 doc by object id
db.persons.deleteOne({
    _id: ObjectId("662725e7a42bafb09992dee0")
})


// insert 1 doc with the attrs
db.persons.insert({
        name: "Pang Ching Kuang",
        age: 18,
        gender: "M",
        hobbies: ["sleep", "coding"]
    })
    

// insert many doc with attrs    
db.persons.insertMany([
  { name: "Tan Ah Khoon", age: 20, gender: "M", hobbies: [ "food", "electronics"] }, 
  { name: "Tan Chee Kiong", age: 32, gender: "M", hobbies: [ "cycling", "swimming", "soccer"] }, 
  { name: "Darryl Ng", age: 48, gender: "M", hobbies: [ "shopping", "sleeping"] }, 
  { name: "Matheleu", age: 7, gender: "M", hobbies: [ "reading", "electronics"] }, 
  { name: "Nicole", age: 18, gender: "F", hobbies: [ "music", "reading"] }, 
  { name: "Germis", age: 60, gender: "F", hobbies: [ "music", "reading"] }
                      ])
        
// filter by gender, update 1 doc based on attrs
db.persons.updateOne(
    {gender: "F"}, // criteria
    {$set: {name:"Darrylly"}, $inc: {age:1} } // what I wanna set
                     ) 
            
// slide 12 UPSERT
db.persons.update(
    {_id: ObjectId("66272adca42bafb09992dee1")}, // filter by objectid
    {$set: {name:"Name changed", age: 1, gender: "F"}}, // update by fields
    {upsert: true} // use upsert to prevent duplicates
                 )
        

db.movies.find({})
        
db.movies.update(
    {Rated: "PG"}, // filter by Rated attr
    {$set: {Metascore: 60}} // update metascore
                )
        
       
 // use test
        
        
        
// slide 17 Text Searches
db.movies.createIndex({
           Title: "text" // create a textIndex for Title field
                     })
        
// show the indexes
db.movies.getIndexes()
// drop index
db.movies.dropIndex("Title_text")
        
// create index for all fields        
db.movies.createIndex({
           "$**": "text"
        })
        
// drop all indexes         
db.movies.dropIndexes()
        
// after all field indexes created, search textentire collection 
db.movies.find({
            $text: {
                $search: "Legend",
                $caseSensitive: false   
                    }
               })
   
         
db.persons.dropIndexes()
         
db.persons.createIndex({
           "$**": "text"
        })
        
        
// create index for 'name' field        
db.persons.createIndex({ name: "text" });
        
db.persons.getIndexes();
// text search        
db.persons.find({
            $text: {
                $search: "nicole",
                $caseSensitive: false     
            }
        })
         
         
 // text search and see metascore on matchability        
db.persons.find(
        {
            $text: {$search: "niCOle"}
        },
        {
            score: {
                $meta: "textScore"
            }
        }
        )
        
        
// use inventory
        
// insert doc into inventory        
db.inventory.insert({
            item: "game console",
            instock: [
            {warehouse: "Clementi", qty: 10},
            {warehouse: "Eunos", qty: 90}
            ]  
        })
        
      
// find doc with warehouse in Eunos     
db.inventory.find({
            "instock.warehouse": "Eunos"
        })
        
        
// find doc any elem that meets both criteria in same arr       
db.inventory.find({
    $and: [
        {"instock.warehouse" : "Clementi"},
        {"instock.qty" : {$gte: 5}}
          ]
        })
        
// find 1 elem that meets both criteria
db.inventory.find(
    {instock:
        { $elemMatch: {
            warehouse: "Clementi",
            qty: {$gte: 5}
                      }
                  }
              }
          )
          

// update all warehouse in the arr with Ang Mo Kio
db.inventory.updateMany(
    { "instock.warehouse": "Ang Mo Kio"},
    {
        $inc: { "instock.$[].qty": 100 }
    }
                        )
          
          
              
db.inventory.find({})
          
// filter by objectid set index 1 instock.qty to 555
db.inventory.update(
    {"_id": ObjectId("662766b05c6df3641428a47e")},
        {
            $set: { "instock.1.qty": 5555 }
        }
           )

// add new elem to instock arr
db.inventory.update(
          {"_id": ObjectId("662753475c6df3641428a3ce")},
          { $push: {
                  instock: {warehouse: "Eunos", qty: 30}
              }
          }
          )
          
// remove 1 elem from instock arr from back, if front is -1
db.inventory.update(
          {"_id": ObjectId("662766b05c6df3641428a47e")},
          {
              $pop: {
                 instock: 1
              }
          }
          )
          
          
db.inventory.find({})
         

// use control variable in a for loop
db.inventory.updateMany(
         {"instock.warehouse": "Clementi"}, // filter by warehouse
         { 
             $set: { "instock.$[elem].qty": 0 } // set qty to 0
         },
         {
             arrayFilters: [
                { "elem.qty" : {$lt: -34}} // filter by qty lt -34
             ]
         }
         )
  
  
db.inventory.find({})
         
        
        
// slide 16
db.persons.find({
            age: {$gte: 20}
        })
        
// filter by age gte 20, project only id, name, gender        
db.persons.find({
            age: {$gte: 20}
        },
        {_id: 1, name:1, age: 1, gender: 1}
        )
        

db.movies.find({})

// create indexes for all fields
db.movies.createIndex(
            {"$**": "text"}
        )

// text searches        
db.movies.find(
        {$text:{
            $search: "avatar",
            $caseSensitive: false
        }
        },
         {score: {$meta: "textScore"}}
        )
        

db.movies.getIndexes()

        
db.movies.find(
        {Genre: "Sci-Fi"}
        )
        
// filter by genre containing any of $in         
db.movies.find(
{ 
    "Genre": 
    {$in: 
        ["Sci-Fi", "Horro", "Adventure"]}
    }
        )
        
// filter by genre that must contain all scifi and horror
db.movies.find({
            Genre: {$all: ["Sci-Fi", "Horror"]}
        })
        
        