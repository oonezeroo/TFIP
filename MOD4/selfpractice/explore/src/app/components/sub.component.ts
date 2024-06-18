import { Component, Input, OnInit, Output, inject } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Subject } from 'rxjs';
import { nonWhiteSpace } from '../custom-validator';

@Component({
  selector: 'app-sub',
  templateUrl: './sub.component.html',
  styleUrl: './sub.component.css'
})
export class SubComponent implements OnInit {

  @Input()
  Input!: string;

  title: string = "This is title";

  image: string = "/assets/DP.jpeg"

  private readonly fb = inject(FormBuilder);

  regForm!: FormGroup;

  ngOnInit(): void {
    this.regForm = this.fb.group({
      name: this.fb.control<string>('', [Validators.required, nonWhiteSpace])
    })
  }

  @Output()
  outputClick = new Subject<string>();

  process() {
    console.log(this.regForm.value)
    this.outputClick.next(this.regForm.value)
  }

  viewChild() {
    console.log("viewchild in child");
  }

  
  
}
