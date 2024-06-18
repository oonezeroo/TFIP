import { Injectable } from '@angular/core';
import Dexie from 'dexie';
import { employee, employeeDexieModel } from './models';

@Injectable({
  providedIn: 'root'
})
export class DexieService extends Dexie{

  employee!: Dexie.Table<employeeDexieModel, string>

  constructor() {
    super('dexie.db')

    this.version(1).stores({
      employee: 'id'

    })
    this.employee = this.table('employee')
  }


}


