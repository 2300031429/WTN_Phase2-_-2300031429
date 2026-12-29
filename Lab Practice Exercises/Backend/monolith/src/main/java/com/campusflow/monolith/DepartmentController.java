package com.campusflow.monolith;
import org.springframework.web.bind.annotation.*;import jakarta.validation.Valid;import java.util.*;
@RestController @RequestMapping({"/departments","/api/departments"}) public class DepartmentController {
 private final DepartmentRepository repository;public DepartmentController(DepartmentRepository repository){this.repository=repository;}
 @GetMapping public List<Department> list(){return repository.findAll();} @PostMapping public Department add(@Valid @RequestBody Department value){value.id=null;return repository.save(value);}
}