package com.campusflow.studentservice;
import java.util.*;import org.springframework.stereotype.Service;import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
@Service public class CourseLookup {private final CourseClient client;public CourseLookup(CourseClient client){this.client=client;}
 @CircuitBreaker(name="courses",fallbackMethod="fallback") public Map<String,Object> courses(){return Map.of("available",true,"courses",client.courses());}
 public Map<String,Object> fallback(Throwable cause){return Map.of("available",false,"courses",List.of(),"message","Course Service unavailable; try again shortly");}
}