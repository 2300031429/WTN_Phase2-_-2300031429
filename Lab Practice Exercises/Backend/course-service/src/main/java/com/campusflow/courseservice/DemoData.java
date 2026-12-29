package com.campusflow.courseservice;
import org.springframework.context.annotation.*;import org.springframework.boot.CommandLineRunner;
@Configuration public class DemoData {
 @Bean @org.springframework.boot.autoconfigure.condition.ConditionalOnProperty(name="campus.seed",havingValue="true",matchIfMissing=true)
 CommandLineRunner demoSeed(CourseRepository courses){return args->{if(courses.count()==0){for(String[] data:new String[][]{{"CS101","Java Programming"},{"CS202","Web Development"},{"CS303","Database Systems"}}){Course c=new Course();c.courseCode=data[0];c.courseName=data[1];c.credits=3;courses.save(c);}}};}
}