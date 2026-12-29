package com.campusflow.studentservice;
import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;import java.util.*;import org.springframework.data.domain.*;
@Service public class StudentService {
 private final StudentRepository repository;
 public StudentService(StudentRepository repository){this.repository=repository;}
 public List<Student> all(){return repository.findAll(Sort.by("studentId"));}
 public Student get(Long id){return repository.findById(id).orElseThrow(()->new StudentNotFoundException("Student "+id+" not found"));}
 @Transactional public Student create(StudentRequest request){if(repository.findByEmailIgnoreCase(request.email()).isPresent())throw new DuplicateStudentException("Email already exists");return repository.save(apply(new Student(),request));}
 @Transactional public Student update(Long id,StudentRequest request){Student student=get(id);repository.findByEmailIgnoreCase(request.email()).filter(other->!Objects.equals(other.studentId,id)).ifPresent(other->{throw new DuplicateStudentException("Email already exists");});return repository.save(apply(student,request));}
 @Transactional public void delete(Long id){get(id);repository.deleteById(id);}
 public Page<Student> page(Pageable pageable){return repository.findAll(pageable);}
 public List<Student> search(String department,String name,Integer minimum){
 if(department!=null && minimum!=null)return repository.topByDepartment(department,minimum);
 if(department!=null)return repository.findByDepartment(department);
 if(name!=null)return repository.findByStudentNameContainingIgnoreCase(name);
 if(minimum!=null)return repository.findByMarksGreaterThan(minimum);
 return all();
 }
 public List<Student> exactName(String name){return repository.findByStudentName(name);}
 public Double average(){return repository.averageMarks();}
 private Student apply(Student student,StudentRequest r){if(r.marks()==null||r.marks()<0||r.marks()>100)throw new InvalidMarksException("Marks must be between 0 and 100");student.studentName=r.studentName().trim();student.department=r.department().trim();student.email=r.email().trim().toLowerCase(Locale.ROOT);student.marks=r.marks();student.rollNumber=r.rollNumber();student.gender=r.gender();return student;}
}