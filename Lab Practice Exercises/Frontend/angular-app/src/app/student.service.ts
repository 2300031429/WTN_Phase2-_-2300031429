import {Injectable,inject} from '@angular/core';
import {HttpClient} from '@angular/common/http';
export interface Student {studentId:number;studentName:string;department:string;email:string;marks:number;rollNumber:string;gender:string}
export type StudentInput=Omit<Student,'studentId'>;
@Injectable({providedIn:'root'})
export class StudentService {
 private http=inject(HttpClient);
 private base='/api/students';
 getStudents(){return this.http.get<Student[]>(this.base)}
 getStudentById(id:number){return this.http.get<Student>(this.base+'/'+id)}
 addStudent(student:StudentInput){return this.http.post<Student>(this.base,student)}
 updateStudent(id:number,student:StudentInput){return this.http.put<Student>(this.base+'/'+id,student)}
 deleteStudent(id:number){return this.http.delete<void>(this.base+'/'+id)}
}
