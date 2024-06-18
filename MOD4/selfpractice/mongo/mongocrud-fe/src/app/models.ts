export interface employee {
    _id: string
    firstname: string
    lastname: string
    email: string
    picurl: string
}


export type employeeDexieModel = {
    id: string
    employeelist: employee[],
    timestamp: number;
}

export type employeeInfo = {
    _id: string
    firstname: string
    lastname: string
    email: string
    picurl: string
}
