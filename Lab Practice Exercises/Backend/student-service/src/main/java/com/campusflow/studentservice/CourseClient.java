package com.campusflow.studentservice;
import org.springframework.cloud.openfeign.FeignClient;import org.springframework.web.bind.annotation.GetMapping;import java.util.*;
@FeignClient(name="course-service",configuration=FeignAuth.class) public interface CourseClient {@GetMapping("/courses") List<Map<String,Object>> courses();}