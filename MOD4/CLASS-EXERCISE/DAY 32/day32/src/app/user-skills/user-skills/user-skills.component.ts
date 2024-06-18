import { AfterContentChecked, AfterContentInit, AfterViewChecked, AfterViewInit, Component, DoCheck, OnChanges, OnDestroy, OnInit, SimpleChanges } from '@angular/core';
import { FormArray, FormBuilder, FormGroup } from '@angular/forms';

@Component({
  selector: 'app-user-skills',
  templateUrl: './user-skills.component.html',
  styleUrl: './user-skills.component.css'
})
export class UserSkillsComponent implements OnInit
// , OnChanges, DoCheck, AfterContentInit, AfterContentChecked, AfterViewInit, AfterViewChecked, OnDestroy
{

  skillForm!: FormGroup;

  // 1st lifecycle method
  constructor(private formBuilder: FormBuilder){
    console.log("user skills constructor triggered")
  }
  // ngAfterContentInit(): void {
  //   console.log("user skills af content init triggered")

  // }
  // ngAfterContentChecked(): void {
  //   console.log("user skills aft content check triggered")

  // }
  // ngAfterViewInit(): void {
  //   console.log("user skills after view init triggered")

  // }
  // ngAfterViewChecked(): void {
  //   console.log("user skills aft view check triggered")

  // }
  // ngOnDestroy(): void {
  //   console.log("user skills ondestroy triggered")
  // }

  // ngOnChanges(changes: SimpleChanges): void {
  //   if (changes['name'].currentValue != changes['name'].previousValue) {
  //     console.log('Current: Previoys : ' + changes['name'].currentValue + '<==>' + changes['name'].previousValue)
  //   }
  // }

  // ngDoCheck() {
  //   console.log("user skills docheck triggered")
  // }

  ngOnInit(): void{
    console.log("user skills onnit triggered")

    this.skillForm = this.formBuilder.group({
      name: '',
      skills: this.formBuilder.array([])
    })
  }

  getSkills(): FormArray {
    return this.skillForm.get("skills") as FormArray;
  }

  onSubmit() {
    console.log(this.skillForm.value)
  }

  newSkill(): FormGroup{
    return this.formBuilder.group({
      Skills: '',
      Experience: ''
    })
  }

  addSkill(){
    this.getSkills().push(this.newSkill())
  }
}
