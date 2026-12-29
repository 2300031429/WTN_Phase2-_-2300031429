package com.campusflow.marksservice;
import org.springframework.stereotype.Service;import org.springframework.http.HttpStatus;import org.springframework.web.server.ResponseStatusException;import java.util.*;
@Service public class MarkService {
 private final MarkRepository repo;public MarkService(MarkRepository repo){this.repo=repo;}
 public List<Mark> all(){return repo.findAll();} public Mark get(Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Mark not found"));}
 public Mark create(Mark value){value.id=null;return repo.save(value);}
 public Mark update(Long id,Mark value){get(id);value.id=id;return repo.save(value);}
 public void delete(Long id){get(id);repo.deleteById(id);}
}