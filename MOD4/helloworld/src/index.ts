// let age: number = 20;
// if (age <50) {
//     age += 10
// }
// console.log(age)

// let sales = 123_456_789;
// let course = 'TypeScript';
// let is_published = true;
// let level;
// level = 1;
// level = 'a';

// function render(document: any) {
//     console.log(document);

// }

// array
// let numbers: number[] = [];
// numbers.forEach(n => n.)
// numbers[0] = 1;
// numbers[1] = '1';



// tuple
// fix length array, best to restrict typle to two value, like key value pairs)
// let user: [number, string] = [1, 'Mosh'];
// user[0].
// user[1].
// user.push(1);

// enum
// const enum Size {Small = 1, Medium, Large};
// let mySize: Size = Size.Medium;
// console.log(mySize);
// enum Size {Small = 's', Medium = 'm', Large = 'l'};

// function calculateTex(income: number, texYear?: number): number {

// function calculateTex(income: number, texYear =2022 ): number {

    
//     if ( texYear < 2022) {
//         return income * 1.2;
//     }
//     return income * 1.3;
// }

// calculateTex(10000);

// object
// let employee: {readonly id: number, name: string, retire: (date: Date) => void} = {
//     id: 1, name: '', 
//     retire: (date : Date) => { 
//         console.log(date)
//     }};
// employee.name = 'Mosh';
// employee.id = 0;

// type alias
// type Employee = {
//     readonly id: number, 
//     name: string, 
//     retire: (date: Date) => void
// }

// let employee: Employee = {
//     id: 1, name: '', 
//     retire: (date : Date) => { 
//         console.log(date)
//     }};
// employee.name = 'Mosh';

//Union types (more than 1 type)
// function kgToLbs(weight: number | string): number {
//     // weight.

//     //narrowing 
//     if (typeof weight === 'number') {
//         return weight * 2.2;
//     } else {
//         return parseInt(weight) * 2.2
//     }
// }

// kgToLbs(10);
// kgToLbs('10kg');


// let weight: number & string;
// type Draggable = {
//     drag: () => void
// };

// type Resizable = {
//     resize: () => void
// };

// type UIWidget = Draggable & Resizable;

// let textBox: UIWidget ={
//     drag: () => {},
//     resize: () => {}
// }



// literal type 
// type Quantity = 50 |100;
// let quantity: Quantity = 100;

// type Metric = 'cm'|'m'
// let metric: Metric = "cm"

// function greet(name: string | null |undefined) {
//     if (name) {
//         console.log(name.toUpperCase)
//     } else {
//         console.log("Hola")
//     }
// }

// greet(undefined);


// Optional chaining
// type Customer = {
//     birthday?: Date
// };

// function getCustomer(id: number): Customer | null | undefined {
//     return id === 0 ? null : {birthday: new Date()}
// }

// let customer = getCustomer(1);
// if (customer !== null && customer !== undefined) 
    // console.log(customer?.birthday?.getFullYear()); // optional property access operator
// only if customer has birthday, if not it will be undefine

// optional element access operator
// if (customers !== null && customers !== undefined)
    // customers?.[0]

// optional call
// let log: any (messgae: string) => console.log(messgae);
let log: any = null;
    // log.('a'); // gonna crash cuz log is null so we need to use ?
    log?.('a');


