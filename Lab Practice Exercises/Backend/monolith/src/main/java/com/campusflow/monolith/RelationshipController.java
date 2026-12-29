package com.campusflow.monolith;
import org.springframework.web.bind.annotation.*;import org.springframework.transaction.annotation.Transactional;import org.springframework.web.server.ResponseStatusException;import org.springframework.http.HttpStatus;import jakarta.validation.Valid;
@RestController @RequestMapping({"/students/{id}","/api/students/{id}"}) public class RelationshipController {
 private final StudentRepository students;private final CourseRepository courses;private final DepartmentRepository departments;
 public RelationshipController(StudentRepository students,CourseRepository courses,DepartmentRepository departments){this.students=students;this.courses=courses;this.departments=departments;}
 private Student student(Long id){return students.findById(id).orElseThrow(()->new StudentNotFoundException("Student not found"));}
 @PutMapping("/address") @Transactional public Student address(@PathVariable Long id,@Valid @RequestBody Address address){Student student=student(id);address.id=null;student.address=address;return students.save(student);}
 @PutMapping("/department/{departmentId}") @Transactional public Student department(@PathVariable Long id,@PathVariable Long departmentId){Student student=student(id);Department dep=departments.findById(departmentId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Department not found"));student.academicDepartment=dep;student.department=dep.departmentName;return students.save(student);}
 @PutMapping("/courses/{courseId}") @Transactional public Student enroll(@PathVariable Long id,@PathVariable Long courseId){Student s=student(id);s.courses.add(courses.findById(courseId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Course missing")));return students.save(s);}
}