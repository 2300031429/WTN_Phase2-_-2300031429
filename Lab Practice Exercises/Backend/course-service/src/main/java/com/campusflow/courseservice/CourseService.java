package com.campusflow.courseservice;
import org.springframework.stereotype.Service;import org.springframework.http.HttpStatus;import org.springframework.web.server.ResponseStatusException;import java.util.*;
@Service public class CourseService {
 private final CourseRepository repo;public CourseService(CourseRepository repo){this.repo=repo;}
 public List<Course> all(){return repo.findAll();} public Course get(Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Course not found"));}
 public Course create(Course value){value.id=null;return repo.save(value);}
 public Course update(Long id,Course value){get(id);value.id=id;return repo.save(value);}
 public void delete(Long id){get(id);repo.deleteById(id);}
}