package com.campusflow.marksservice;
import org.springframework.context.annotation.*;import org.springframework.boot.CommandLineRunner;
@Configuration public class DemoData {
 @Bean @org.springframework.boot.autoconfigure.condition.ConditionalOnProperty(name="campus.seed",havingValue="true",matchIfMissing=true)
 CommandLineRunner demoSeed(MarkRepository marks){return args->{if(marks.count()==0){Mark m=new Mark();m.studentId=1L;m.courseId=1L;m.score=92;marks.save(m);}};}
}