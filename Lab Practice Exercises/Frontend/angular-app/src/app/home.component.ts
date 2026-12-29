import {Component,OnInit,inject} from '@angular/core';
import {CommonModule} from '@angular/common';
import {RouterLink} from '@angular/router';
import {MatButtonModule} from '@angular/material/button';
import {Student,StudentService} from './student.service';
@Component({standalone:true,imports:[CommonModule,RouterLink,MatButtonModule],template:`
<header><div><small>ACADEMIC WORKSPACE</small><h1>Student overview</h1><p>Academic records and performance at a glance.</p></div><a mat-flat-button routerLink="/add-student">Register student</a></header>
@if(loading){<div class="notice">Loading student records…</div>}@if(error){<div class="error">{{error}} <button mat-button (click)="load()">Retry</button></div>}
<div class="metrics"><div class="metric"><span>Total students</span><strong>{{students.length}}</strong></div><div class="metric"><span>Average marks</span><strong>{{average | number:'1.1-1'}}%</strong></div><div class="metric"><span>Passing students</span><strong>{{passing}}</strong></div><div class="metric"><span>Departments</span><strong>{{departments.length}}</strong></div></div>
<div class="panel"><h2>Department enrollment</h2>@for(d of departments;track d){<p class="bar-row">{{d}}<span class="track"><span [style.width.%]="count(d)/students.length*100"></span></span>{{count(d)}}</p>}@empty{<p>No records yet.</p>}</div>
<div class="panel"><h2>Recent students</h2>@for(s of students.slice(-5).reverse();track s.studentId){<p><a [routerLink]="['/students',s.studentId]">{{s.studentName}}</a> · {{s.department}} · {{s.marks}} marks</p>}</div>
`})
export class HomeComponent implements OnInit{
 private service=inject(StudentService);students:Student[]=[];loading=true;error='';
 ngOnInit(){this.load()}
 load(){this.loading=true;this.error='';this.service.getStudents().subscribe({next:s=>{this.students=s;this.loading=false},error:e=>{this.error=e.message;this.loading=false}})}
 get average(){return this.students.length?this.students.reduce((n,s)=>n+s.marks,0)/this.students.length:0}
 get passing(){return this.students.filter(s=>s.marks>=40).length}
 get departments(){return [...new Set(this.students.map(s=>s.department))]}
 count(d:string){return this.students.filter(s=>s.department===d).length}
}
