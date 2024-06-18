// scala type
// let a = 3
// // reference type
// let nums = [1, 2, 3]

// let obj = {name: 'fred'}

// // function type
// let hello = (name) => console.log(`hello, ${name}`)

// console.log('a', a, typeof a)
// console.log('nums', nums, typeof nums)
// console.log('obj', obj, typeof obj)
// console.log('hello', hello, typeof hello)



const power = (x, y ) => {
    let sum = 1
    for (let index = 0; index < array.length; index++) 
       sum *= x
    return x 
    
}


const mkP = (n) => {
    return (x) => {
        let sum = 1
        for (let index = 0; index < n; index++) 
           sum *= x
        return sum
    }
 }


 const square = mkP(2)

 const cube = mkP(3)

 console.log("square", square(4))
 console.log("cube", cube(4))