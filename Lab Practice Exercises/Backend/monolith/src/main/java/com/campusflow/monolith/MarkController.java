package com.campusflow.monolith;
import org.springframework.web.bind.annotation.*;import org.springframework.http.HttpStatus;import jakarta.validation.Valid;import java.util.*;
@RestController @RequestMapping({"/marks","/api/marks"}) public class MarkController {
 private final MarkService service;public MarkController(MarkService service){this.service=service;}
 @GetMapping public List<Mark> all(){return service.all();}
 @GetMapping("/{id}") public Mark get(@PathVariable Long id){return service.get(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Mark create(@Valid @RequestBody Mark value){return service.create(value);}
 @PutMapping("/{id}") public Mark update(@PathVariable Long id,@Valid @RequestBody Mark value){return service.update(id,value);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
}