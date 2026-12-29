package com.campusflow.monolith;
import org.springframework.web.bind.annotation.*;import org.springframework.http.HttpStatus;import jakarta.validation.Valid;import java.util.*;
@RestController @RequestMapping({"/courses","/api/courses"}) public class CourseController {
 private final CourseService service;public CourseController(CourseService service){this.service=service;}
 @GetMapping public List<Course> all(){return service.all();}
 @GetMapping("/{id}") public Course get(@PathVariable Long id){return service.get(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Course create(@Valid @RequestBody Course value){return service.create(value);}
 @PutMapping("/{id}") public Course update(@PathVariable Long id,@Valid @RequestBody Course value){return service.update(id,value);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
}