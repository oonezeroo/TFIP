const p = new Promise((resolve, reject) => {
  setTimeout(() => {
    console.log(">>> timeout")
    //  reject("failed!!!")
     resolve("timeout completed") // this value comes into then
  }, 1000)
})


p.then(
    // resolve()
    (value) => {
        console.info(">>> 1st then promise resolved", value) // whatever passed in resolve will call this
        //throw "this is an error"
        // return (new Date() ) // this auto wrapped in promise, and promise is auto resolved
        // return Promise.resolve(new Date()) // if no return means return void
        throw "hello"
    }
).then( // only if above resolve then it can call this
    (value) => {
        console.info(">>> 2nd then", value)
    },
    (value) => { console.error(">>> catch in 2nd then", value) } // even tho it's a catch, it return null value, it's still considered a catch
)

.catch(
    // reject()
    (value) => {
        console.error(`Error::: ${value}`)
        throw "value from 1st catch" // it's like if else (functional way of sequencing)
        //return "value from the 1st catch" // will call 3rd then if success resolve
        // return Promise.reject("value from 1st catch")
    }

) 
.then(
    (value) => {
        console.info(">>> 3rd then", value)
    }
)
.catch(
    (value) => {
        console.error(">>> 2nd catch: ", value)
    }
).finally(
    () => {
        console.info(">>> finally")
    }
)

// console.log(">>> after promise", p) // fall right thru before timeout fires

// ALL IN ALL
/* if return, it wraps in Promise, it's a good case
if throw , it rejects the promise
*/