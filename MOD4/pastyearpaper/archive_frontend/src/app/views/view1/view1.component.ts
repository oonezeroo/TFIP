import { Component, ElementRef, OnDestroy, OnInit, ViewChild, inject } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ArchiveService } from '../../archive.service';
import { Subscription } from 'rxjs';
import { Router } from '@angular/router';

@Component({
  selector: 'app-view1',
  templateUrl: './view1.component.html',
  styleUrl: './view1.component.css',
})
export class View1Component implements OnInit, OnDestroy {

  private readonly service = inject(ArchiveService);
  private readonly fb = inject(FormBuilder);
  private readonly router = inject(Router);

  sub$!: Subscription;

  form!: FormGroup;

  @ViewChild('file') file!: ElementRef

  ngOnInit(): void {
    this.createForm();
  }

  createForm() {
    this.form = this.fb.group({
      name: this.fb.control('', [Validators.required]),
      title: this.fb.control('', [Validators.required]),
      comments: this.fb.control(''),
      file: this.fb.control('', [Validators.required]),
      fileSource: this.fb.control('', [Validators.required]),
    });
  }

  onFileChange(event: any) {
    if (event.target.files.length > 0) {
      const file = event.target.files[0];
      this.form.patchValue({
        fileSource: file,
      });
    }
  }
  submit() {
    const formData = new FormData();
    formData.append('name', this.form.get('name')?.value);
    formData.append('title', this.form.get('title')?.value);
    formData.append('comments', this.form.get('comments')?.value);
    formData.append('file', this.file.nativeElement.files[0])

    this.sub$ = this.service.save(formData).subscribe({
      next: (response) => {
        console.log('Submit function called');
        console.log('Response body:', response);
        this.router.navigate(['/list']);
      },
      error: (error) => {
        console.error('Error saving archive:', error);
      },
    });
  }

  ngOnDestroy(): void {
    this.sub$.unsubscribe();
  }
}
