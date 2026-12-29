package com.campusflow.studentservice;
import org.springframework.web.bind.annotation.ResponseStatus;import org.springframework.http.HttpStatus;
@ResponseStatus(HttpStatus.CONFLICT) public class DuplicateStudentException extends RuntimeException {public DuplicateStudentException(String message){super(message);}}