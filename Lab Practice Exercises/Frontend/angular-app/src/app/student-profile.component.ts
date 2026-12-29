import {Component,OnInit,inject} from '@angular/core';
import {CommonModule} from '@angular/common';
import {FormsModule} from '@angular/forms';
import {ActivatedRoute,RouterLink} from '@angular/router';
import {Student,StudentService} from './student.service';
@Component({standalone:true,imports:[CommonModule,FormsModule,RouterLink],template:`
<header><div><small>ACADEMIC WORKSPACE</small><h1>Student profile</h1><p>Interpolation and data binding practice.</p></div></header>
@if(loading){<p class="notice">Loading…</p>}@if(error){<p class="error">{{error}}</p>}@if(student;as s){<div class="panel"><h2>{{s.studentName | uppercase}}</h2><p>{{s.email}} · {{s.department}} · {{s.marks}}</p><label>Local profile preview <input [(ngModel)]="previewName" placeholder="Edit preview name"></label><p>{{previewName}}</p><button [disabled]="!previewName" (click)="previewName=s.studentName">Reset preview</button><p><a [routerLink]="['/students',s.studentId,'edit']">Edit stored profile</a></p></div>}
`})
export class StudentProfileComponent implements OnInit{
 private route=inject(ActivatedRoute);private service=inject(StudentService);student:Student|null=null;loading=true;error='';previewName='';
 ngOnInit(){this.service.getStudentById(Number(this.route.snapshot.paramMap.get('id'))).subscribe({next:s=>{this.student=s;this.previewName=s.studentName;this.loading=false},error:e=>{this.error=e.message;this.loading=false}})}
}
