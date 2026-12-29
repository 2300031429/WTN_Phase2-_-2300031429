interface StudentInfo { studentId:number; studentName:string; department:string; marks:number }
class Student implements StudentInfo {
 constructor(public studentId:number,public studentName:string,public department:string,public marks:number){}
 result():string{return this.marks>=40?'Pass':'Fail'}
 details():string{return this.studentId+' | '+this.studentName+' | '+this.department+' | '+this.marks+' | '+this.result()}
}
class GraduateStudent extends Student{
 constructor(id:number,name:string,department:string,marks:number,public project:string){super(id,name,department,marks)}
 override details(){return super.details()+' | Project: '+this.project}
}
const institution:string='CampusFlow'
const subjects:string[]=['Java','SQL','React']
let total:number=0
const students:Student[]=[new Student(1,'Ananya','CSE',92),new Student(2,'Rohan','ECE',78),new GraduateStudent(3,'Chetan','CSE',88,'CampusFlow')]
function average(values:number[]):number{return values.length?values.reduce((a,b)=>a+b,0)/values.length:0}
for(const student of students){total+=student.marks;console.log(student.details())}
console.log(institution,subjects,'Total',total,'Average',average(students.map(s=>s.marks)))
if(average(students.map(s=>s.marks))>=40)console.log('Class average is passing')
