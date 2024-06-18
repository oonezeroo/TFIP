import { Component, OnInit } from '@angular/core';
import { AbstractControl, FormArray, FormBuilder, FormGroup, ValidationErrors, Validators } from '@angular/forms';
import { User } from '../model/user';
import { nonWhiteSpace } from '../custom-validation';

@Component({
  selector: 'app-user',
  templateUrl: './user.component.html',
  styleUrl: './user.component.css'
})
export class UserComponent implements OnInit{


  // define form group
  userForm!: FormGroup;
  foodArray!: FormArray;

  // refer to constructor in User Model
  user: User = new User('', '', '', []);
  food1!: FormGroup<any>;


  constructor(private formBuilder: FormBuilder) {

  }



  ngOnInit(): void {
    this.foodArray = this.formBuilder.array([])

    this.userForm = this.formBuilder.group({
      lastname: this.formBuilder.control<string>('', [Validators.required, Validators.minLength(1), Validators.maxLength(50)]),
      firstname: this.formBuilder.control<string>('', [Validators.required, Validators.minLength(1), Validators.maxLength(50)]),
      email: this.formBuilder.control<string>('', [Validators.required, Validators.email , nonWhiteSpace ]),
      foods: this.foodArray // this.formBuilder.array([])
    })
  }

  
  

  addNewFood() {
    // const foodItem = this.formBuilder.control({
    //   f1: this.formBuilder.control('')
    // })
    this.food1 = this.formBuilder.group({
      f1: this.formBuilder.control<string>('')
    });

    this.foodArray.push(this.food1)
  }

  deleteFood(idx: number) {
    this.foodArray.removeAt(idx)
  }

  processUserForm(){
    const userInfo = this.userForm.value 
    console.log("User info posted: " + userInfo)
    console.log("the user arrays: " + this.user)

    for (var food of userInfo.foods) {
      console.log("User Info Food:" + food.f1);
    }
  }




}
