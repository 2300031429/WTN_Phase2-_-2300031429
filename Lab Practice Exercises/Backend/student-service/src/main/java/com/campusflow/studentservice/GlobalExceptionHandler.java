package com.campusflow.studentservice;
import java.util.*;import org.springframework.http.*;import org.springframework.web.bind.annotation.*;import org.springframework.web.bind.MethodArgumentNotValidException;import org.springframework.dao.DataIntegrityViolationException;
@RestControllerAdvice public class GlobalExceptionHandler {
 @ExceptionHandler(StudentNotFoundException.class) ResponseEntity<?> missing(StudentNotFoundException e){return error(HttpStatus.NOT_FOUND,e.getMessage());}
 @ExceptionHandler(DuplicateStudentException.class) ResponseEntity<?> duplicate(DuplicateStudentException e){return error(HttpStatus.CONFLICT,e.getMessage());}
 @ExceptionHandler(InvalidMarksException.class) ResponseEntity<?> marks(InvalidMarksException e){return error(HttpStatus.BAD_REQUEST,e.getMessage());}
 @ExceptionHandler(DataIntegrityViolationException.class) ResponseEntity<?> conflict(DataIntegrityViolationException e){return error(HttpStatus.CONFLICT,"A record violates a unique or relationship constraint.");}
 @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<?> invalid(MethodArgumentNotValidException e){Map<String,String> fields=new TreeMap<>();e.getBindingResult().getFieldErrors().forEach(f->fields.put(f.getField(),f.getDefaultMessage()));return ResponseEntity.badRequest().body(Map.of("message","Validation failed","fields",fields));}
 private ResponseEntity<?> error(HttpStatus status,String message){return ResponseEntity.status(status).body(Map.of("message",message,"status",status.value()));}
}