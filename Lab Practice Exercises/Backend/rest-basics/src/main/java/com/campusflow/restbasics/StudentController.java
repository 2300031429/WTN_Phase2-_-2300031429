package com.campusflow.restbasics;
import java.util.*;import java.util.concurrent.ConcurrentHashMap;import java.util.concurrent.atomic.AtomicLong;
import org.springframework.web.bind.annotation.*;import org.springframework.http.*;
@RestController @RequestMapping("/students")
public class StudentController {
 private final Map<Long,Student> students=new ConcurrentHashMap<>();private final AtomicLong sequence=new AtomicLong();
 @GetMapping public Collection<Student> all(){return students.values();}
 @GetMapping("/{id}") public ResponseEntity<Student> get(@PathVariable Long id){return ResponseEntity.of(Optional.ofNullable(students.get(id)));}
 @PostMapping public ResponseEntity<Student> create(@RequestBody Student s){long id=sequence.incrementAndGet();Student item=new Student(id,s.studentName(),s.department(),s.email(),s.marks());students.put(id,item);return ResponseEntity.status(201).body(item);}
 @PutMapping("/{id}") public ResponseEntity<Student> update(@PathVariable Long id,@RequestBody Student s){if(!students.containsKey(id))return ResponseEntity.notFound().build();Student item=new Student(id,s.studentName(),s.department(),s.email(),s.marks());students.put(id,item);return ResponseEntity.ok(item);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){return students.remove(id)==null?ResponseEntity.notFound().build():ResponseEntity.noContent().build();}
}