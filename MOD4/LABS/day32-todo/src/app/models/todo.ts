export class Todo {

    description!: string;
    priority!: string;
    due!: Date | null;
    status!: boolean;
    indexToUpdate!: number | null;

    constructor(description: string, priority: string, due: Date | null, status: boolean, indexToUpdate: number | null = null) {
        this.description = description;
        this.priority = priority;
        this.due = due;
        this.status = status;
        this.indexToUpdate = indexToUpdate
       
    }

}
