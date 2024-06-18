const names = ['fred', 'barney', 'pebbles'];
const newlist = names
    .filter(value => value.length > 4)
    .map(value => value.toUpperCase())

console.log(">>original", names)
console.log("new lsit", newlist)