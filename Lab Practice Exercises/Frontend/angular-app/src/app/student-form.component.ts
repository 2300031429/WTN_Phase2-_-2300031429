import {Component,OnInit,inject} from '@angular/core';
import {CommonModule} from '@angular/common';
import {FormBuilder,ReactiveFormsModule,Validators} from '@angular/forms';
import {ActivatedRoute,Router,RouterLink} from '@angular/router';
import {MatFormFieldModule} from '@angular/material/form-field';
import {MatInputModule} from '@angular/material/input';
import {MatButtonModule} from '@angular/material/button';
import {StudentService,StudentInput} from './student.service';
@Component({standalone:true,imports:[CommonModule,ReactiveFormsModule,RouterLink,MatFormFieldModule,MatInputModule,MatButtonModule],template:`
<header><div><small>ACADEMIC WORKSPACE</small><h1>{{id?'Update student':'Register student'}}</h1><p>Reactive form with field-level validation.</p></div></header><form [formGroup]="form" (ngSubmit)="submit()" class="panel form">
<div class="form-grid">
<mat-form-field appearance="outline"><mat-label>Student name</mat-label><input matInput formControlName="studentName"><mat-error>Name is required (minimum 2 characters).</mat-error></mat-form-field>
<mat-form-field appearance="outline"><mat-label>Roll number</mat-label><input matInput formControlName="rollNumber"><mat-error>Enter 3–24 letters, digits or hyphens.</mat-error></mat-form-field>
<mat-form-field appearance="outline"><mat-label>Email</mat-label><input matInput type="email" formControlName="email"><mat-error>Valid email required.</mat-error></mat-form-field>
<mat-form-field appearance="outline"><mat-label>Department</mat-label><input matInput formControlName="department"><mat-error>Department required.</mat-error></mat-form-field>
<mat-form-field appearance="outline"><mat-label>Gender</mat-label><input matInput formControlName="gender"></mat-form-field>
<mat-form-field appearance="outline"><mat-label>Marks</mat-label><input matInput type="number" formControlName="marks"><mat-error>Marks must be 0–100.</mat-error></mat-form-field>
</div>@if(error){<div class="error">{{error}}</div>}<div class="actions"><a mat-button routerLink="/students">Cancel</a><button mat-flat-button type="submit" [disabled]="form.invalid||busy">{{busy?'Saving…':'Save student'}}</button></div></form>`})
export class StudentFormComponent implements OnInit{
 private fb=inject(FormBuilder);private service=inject(StudentService);private route=inject(ActivatedRoute);private router=inject(Router);
 id:number|null=null;error='';busy=false;
 form=this.fb.nonNullable.group({studentName:['',[Validators.required,Validators.minLength(2)]],rollNumber:['',[Validators.required,Validators.pattern(/^[A-Za-z0-9-]{3,24}$/)]],email:['',[Validators.required,Validators.email]],department:['CSE',Validators.required],gender:['Not specified'],marks:[0,[Validators.required,Validators.min(0),Validators.max(100)]]});
 ngOnInit(){const id=this.route.snapshot.paramMap.get('id');if(id){this.id=Number(id);this.busy=true;this.service.getStudentById(this.id).subscribe({next:s=>{this.form.patchValue(s);this.busy=false},error:e=>{this.error=e.message;this.busy=false}})}}
 submit(){this.form.markAllAsTouched();if(this.form.invalid)return;this.busy=true;this.error='';const value:StudentInput=this.form.getRawValue();const obs=this.id?this.service.updateStudent(this.id,value):this.service.addStudent(value);obs.subscribe({next:()=>this.router.navigate(['/students']),error:e=>{this.error=e.error?.message||e.message;this.busy=false}})}
}
