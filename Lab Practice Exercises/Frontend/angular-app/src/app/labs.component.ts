import {Component,Input,Output,EventEmitter,OnChanges,OnInit,DoCheck,AfterContentInit,AfterContentChecked,AfterViewInit,AfterViewChecked,OnDestroy,SimpleChanges,inject} from '@angular/core';
import {CommonModule} from '@angular/common';
import {FormsModule,NgForm} from '@angular/forms';
import {MatButtonModule} from '@angular/material/button';
import {Student,StudentService,StudentInput} from './student.service';
@Component({selector:'app-student-card',standalone:true,imports:[CommonModule,MatButtonModule],template:`<article class="student-card"><h3>{{student.studentName}}</h3><p>{{student.department}} · {{student.marks}}</p><button mat-button (click)="selected.emit(student)">Select</button></article>`})
export class StudentCardComponent implements OnChanges,OnInit,DoCheck,AfterContentInit,AfterContentChecked,AfterViewInit,AfterViewChecked,OnDestroy {
 @Input({required:true}) student!:Student;@Output() selected=new EventEmitter<Student>();
 ngOnChanges(changes:SimpleChanges){console.log('ngOnChanges',changes)}
 ngOnInit(){console.log('ngOnInit')}
 ngDoCheck(){console.log('ngDoCheck')}
 ngAfterContentInit(){console.log('ngAfterContentInit')}
 ngAfterContentChecked(){console.log('ngAfterContentChecked')}
 ngAfterViewInit(){console.log('ngAfterViewInit')}
 ngAfterViewChecked(){console.log('ngAfterViewChecked')}
 ngOnDestroy(){console.log('ngOnDestroy')}
}
@Component({standalone:true,imports:[CommonModule,FormsModule,MatButtonModule,StudentCardComponent],template:`
<header><div><small>LEARNING WORKSPACE</small><h1>Angular playground</h1><p>Data binding, pipes, communication, lifecycle and template forms.</p></div></header>
<div class="panel"><h2>Directives, control flow and pipes</h2><label>Filter department <select [(ngModel)]="department"><option value="">All</option><option>CSE</option><option>ECE</option></select></label>
@if(visible){<div class="card-grid">@for(s of filtered;track s.studentId){<app-student-card [student]="s" (selected)="selected=$event"/>}@empty{<p>No matching students.</p>}</div>}<button mat-button (click)="visible=!visible">Toggle child lifecycle</button><button mat-button (click)="changeStudent()">Change first input</button>
@if(selected){<p>Parent received: {{selected.studentName | uppercase}}</p>}
@switch(department){@case('CSE'){<p>Computer Science</p>}@case('ECE'){<p>Electronics</p>}@default{<p>All departments</p>}}
<div *ngIf="visible"><p *ngFor="let s of filtered" [ngClass]="s.marks>=40?'pass':'fail'" [ngStyle]="{'font-weight':'600'}">{{s.studentName | lowercase}} · {{s.marks | number:'1.1-1'}}</p></div>
<div [ngSwitch]="department"><p *ngSwitchCase="'CSE'">Traditional switch: CSE</p><p *ngSwitchDefault>Traditional switch: other</p></div>
<p>Today: {{today | date:'mediumDate'}} · Example fee: {{2500 | currency:'INR'}} · Average: {{86.325 | number:'1.2-2'}}</p>
</div>
<form #f="ngForm" (ngSubmit)="submit(f)" class="panel"><h2>Template-driven registration</h2><div class="form-grid"><label>Student name<input name="studentName" [(ngModel)]="form.studentName" required minlength="2" #name="ngModel">@if(name.invalid&&name.touched){<span class="error">Name required, 2 characters minimum.</span>}</label><label>Roll number<input name="rollNumber" [(ngModel)]="form.rollNumber" required pattern="[A-Za-z0-9-]{3,24}"></label><label>Email<input name="email" [(ngModel)]="form.email" required email></label><label>Department<input name="department" [(ngModel)]="form.department" required></label><label>Gender<input name="gender" [(ngModel)]="form.gender"></label><label>Marks<input type="number" name="marks" [(ngModel)]="form.marks" required min="0" max="100"></label></div><button mat-flat-button [disabled]="f.invalid">Submit to backend</button>@if(message){<p>{{message}}</p>}</form>
`})
export class LabsComponent{
 private service=inject(StudentService);today=new Date();department='';visible=true;selected:Student|null=null;message='';
 students:Student[]=[{studentId:1,studentName:'Ananya',department:'CSE',marks:92,email:'a@example.test',gender:'Other',rollNumber:'CF-001'},{studentId:2,studentName:'Rohan',department:'ECE',marks:78,email:'r@example.test',gender:'Other',rollNumber:'CF-002'},{studentId:3,studentName:'Meera',department:'CSE',marks:88,email:'m@example.test',gender:'Other',rollNumber:'CF-003'}];
 form:StudentInput={studentName:'',rollNumber:'',email:'',department:'CSE',gender:'Not specified',marks:0};
 get filtered(){return this.students.filter(s=>!this.department||s.department===this.department)}
 changeStudent(){this.students=this.students.map((s,i)=>i===0?{...s,marks:(s.marks+1)%101}:s)}
 submit(f:NgForm){if(f.invalid)return;this.service.addStudent(this.form).subscribe({next:s=>{this.message='Registered '+s.studentName+' (ID '+s.studentId+')';f.resetForm({department:'CSE',gender:'Not specified',marks:0})},error:e=>this.message=e.error?.message||e.message})}
}
