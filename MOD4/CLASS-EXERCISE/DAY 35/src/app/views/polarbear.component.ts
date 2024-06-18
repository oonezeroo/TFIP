import { Component, OnDestroy, OnInit, inject } from '@angular/core';
import { PolarBearService } from '../polarbear.service';
import { Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';

@Component({
  selector: 'app-polarbear',
  templateUrl: './polarbear.component.html',
  styleUrl: './polarbear.component.css'
})
export class PolarbearComponent implements OnInit, OnDestroy{
 

  image = ""
  private readonly router = inject(Router)
  private readonly polarBearSvc = inject(PolarBearService)
  private readonly formBuilder = inject(FormBuilder)

  form!: FormGroup
  ngOnInit(): void {
    if (!this.polarBearSvc.image) {
      this.router.navigate(['/']) // if cannot load send it back to home page
    }
    this.image = this.polarBearSvc.image

    this.form = this.formBuilder.group({
      email: this.formBuilder.control<string>('', [Validators.required, Validators.email])
    })
  }

  subscribe() {
    this.form.reset()
    this.router.navigate(['/'])
  }

  isFormDirty() {
    return this.form.dirty
  }


  ngOnDestroy(): void {
    throw new Error('Method not implemented.');
  }

}
