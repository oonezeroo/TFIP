import { Component, OnInit, inject } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';

@Component({
  selector: 'app-search',
  templateUrl: './search.component.html',
  styleUrl: './search.component.css'
})
export class SearchComponent implements OnInit{

  form!: FormGroup;

  q: string = ''

  private readonly fb = inject(FormBuilder)
  private readonly router = inject(Router)
  ngOnInit(): void {
    this.form = this.fb.group({
      q: this.fb.control<string>('', [Validators.required])
    })
  }

  search() {
    this.router.navigate(['/movies'], {queryParams: {q: this.form.value['q']}})
    console.log(this.form.value['q'])
  }

}
