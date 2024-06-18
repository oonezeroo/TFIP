import { Component, OnInit, inject } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { inFuture, sgPhoneNumber } from '../custom-validator';

@Component({
  selector: 'app-form',
  templateUrl: './form.component.html',
  styleUrl: './form.component.css'
})
export class FormComponent implements OnInit{
  

  private readonly router = inject(Router)
  private readonly fb = inject(FormBuilder)

  regForm!: FormGroup;

  ngOnInit(): void {
    this.regForm = this.fb.group({
      name: this.fb.control<string>('', [Validators.required, Validators.minLength(3)]),
      email: this.fb.control<string>('', [Validators.required, Validators.email]),
      phone: this.fb.control<number>(NaN, [sgPhoneNumber]),
      dob: this.fb.control<Date>(new Date(), [inFuture])

    })
  }

  process(){}

}
