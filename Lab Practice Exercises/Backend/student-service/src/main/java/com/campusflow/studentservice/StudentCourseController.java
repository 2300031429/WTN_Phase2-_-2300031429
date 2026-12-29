package com.campusflow.studentservice;
import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/students/course-catalog") public class StudentCourseController {private final CourseLookup lookup;public StudentCourseController(CourseLookup lookup){this.lookup=lookup;}@GetMapping public Map<String,Object> catalog(){return lookup.courses();}}