export class User {
    // if no ! (dont assign default value), expects to be no empty
    // lastname: string = "";
    lastname!: string;
    firstname!: string;
    email!: string;
    food!: string[];
    // attribute!: any; 

    constructor(lastname: string, firstname: string, email: string, food: string[]) {
        this.lastname = lastname;
        this.firstname = firstname;
        this.email = email;
        this.food = food;
        // this is referring to class level, without this refers to local variable within scope
    }
}
