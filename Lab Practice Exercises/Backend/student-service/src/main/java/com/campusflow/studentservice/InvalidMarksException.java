package com.campusflow.studentservice;
import org.springframework.web.bind.annotation.ResponseStatus;import org.springframework.http.HttpStatus;
@ResponseStatus(HttpStatus.BAD_REQUEST) public class InvalidMarksException extends RuntimeException {public InvalidMarksException(String message){super(message);}}