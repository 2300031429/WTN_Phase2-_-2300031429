import {Component,AfterViewInit,ViewChild,OnInit,inject} from '@angular/core';
import {CommonModule} from '@angular/common';
import {FormsModule} from '@angular/forms';
import {RouterLink} from '@angular/router';
import {MatTableModule,MatTableDataSource} from '@angular/material/table';
import {MatPaginatorModule,MatPaginator} from '@angular/material/paginator';
import {MatSortModule,MatSort} from '@angular/material/sort';
import {MatFormFieldModule} from '@angular/material/form-field';
import {MatInputModule} from '@angular/material/input';
import {MatButtonModule} from '@angular/material/button';
import {MatDialogModule,MatDialog,MAT_DIALOG_DATA} from '@angular/material/dialog';
import {StudentService,Student} from './student.service';
@Component({standalone:true,imports:[MatDialogModule,MatButtonModule],template:`<h2 mat-dialog-title>Delete student?</h2><mat-dialog-content>Remove {{name}} from the records?</mat-dialog-content><mat-dialog-actions align="end"><button mat-button [mat-dialog-close]="false">Cancel</button><button mat-flat-button [mat-dialog-close]="true">Delete</button></mat-dialog-actions>`})
export class ConfirmDialog {name=inject<string>(MAT_DIALOG_DATA)}
@Component({standalone:true,imports:[CommonModule,FormsModule,RouterLink,MatTableModule,MatPaginatorModule,MatSortModule,MatFormFieldModule,MatInputModule,MatButtonModule,MatDialogModule],template:`
<header><div><small>ACADEMIC WORKSPACE</small><h1>Students</h1><p>Filter, sort and manage student records.</p></div><a mat-flat-button routerLink="/add-student">Add student</a></header>
<div class="panel"><div class="controls"><mat-form-field appearance="outline"><mat-label>Search students</mat-label><input matInput [(ngModel)]="search" (ngModelChange)="filter()"></mat-form-field><label>Department <select [(ngModel)]="department" (ngModelChange)="filter()"><option value="">All departments</option>@for(d of departments;track d){<option [value]="d">{{d}}</option>}</select></label><button mat-button (click)="load()">Refresh</button></div>
@if(loading){<div class="notice">Loading records…</div>}@if(error){<div class="error">{{error}}</div>}
<div class="table-wrap"><table mat-table [dataSource]="source" matSort>
<ng-container matColumnDef="studentId"><th mat-header-cell *matHeaderCellDef mat-sort-header>ID</th><td mat-cell *matCellDef="let s">{{s.studentId}}</td></ng-container>
<ng-container matColumnDef="studentName"><th mat-header-cell *matHeaderCellDef mat-sort-header>Name</th><td mat-cell *matCellDef="let s"><a [routerLink]="['/students',s.studentId]">{{s.studentName}}</a><br><small>{{s.email}}</small></td></ng-container>
<ng-container matColumnDef="department"><th mat-header-cell *matHeaderCellDef mat-sort-header>Department</th><td mat-cell *matCellDef="let s"><span class="tag">{{s.department}}</span></td></ng-container>
<ng-container matColumnDef="marks"><th mat-header-cell *matHeaderCellDef mat-sort-header>Marks</th><td mat-cell *matCellDef="let s">{{s.marks}}</td></ng-container>
<ng-container matColumnDef="status"><th mat-header-cell *matHeaderCellDef>Status</th><td mat-cell *matCellDef="let s"><span [ngClass]="s.marks>=40?'pass':'fail'">{{s.marks>=40?'Pass':'Fail'}}</span></td></ng-container>
<ng-container matColumnDef="actions"><th mat-header-cell *matHeaderCellDef>Actions</th><td mat-cell *matCellDef="let s"><a mat-button [routerLink]="['/students',s.studentId,'edit']">Edit</a><button mat-button (click)="remove(s)">Delete</button></td></ng-container>
<tr mat-header-row *matHeaderRowDef="columns"></tr><tr mat-row *matRowDef="let row; columns:columns"></tr><tr *matNoDataRow><td colspan="6" class="notice">No matching records</td></tr>
</table></div><mat-paginator [pageSize]="5" [pageSizeOptions]="[5,10,20]" showFirstLastButtons/></div>
`})
export class StudentListComponent implements OnInit,AfterViewInit {
 private service=inject(StudentService);private dialog=inject(MatDialog);source=new MatTableDataSource<Student>([]);
 @ViewChild(MatPaginator) paginator!:MatPaginator;@ViewChild(MatSort) sort!:MatSort;
 columns=['studentId','studentName','department','marks','status','actions'];search='';department='';loading=true;error='';departments:string[]=[];
 ngOnInit(){this.source.filterPredicate=(data,filter)=>{const [search,dept]=filter.split('|');return (!dept||data.department===dept)&&JSON.stringify(data).toLowerCase().includes(search)};this.load()}
 ngAfterViewInit(){this.source.paginator=this.paginator;this.source.sort=this.sort}
 load(){this.loading=true;this.error='';this.service.getStudents().subscribe({next:rows=>{this.source.data=rows;this.departments=[...new Set(rows.map(s=>s.department))];this.loading=false},error:e=>{this.error=e.message;this.loading=false}})}
 filter(){this.source.filter=this.search.toLowerCase().replaceAll('|','')+'|'+this.department;this.paginator?.firstPage()}
 remove(s:Student){this.dialog.open(ConfirmDialog,{data:s.studentName}).afterClosed().subscribe(confirmed=>{if(confirmed)this.service.deleteStudent(s.studentId).subscribe({next:()=>this.load(),error:e=>this.error=e.message})})}
}
