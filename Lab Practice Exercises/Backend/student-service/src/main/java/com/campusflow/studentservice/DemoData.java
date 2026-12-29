package com.campusflow.studentservice;
import org.springframework.context.annotation.*;import org.springframework.boot.CommandLineRunner;
@Configuration public class DemoData {
 @Bean @org.springframework.boot.autoconfigure.condition.ConditionalOnProperty(name="campus.seed",havingValue="true",matchIfMissing=true)
 CommandLineRunner demoSeed(StudentRepository students){return args->{if(students.count()==0){String[] names={"Ananya Rao","Rohan Kumar","Meera Shah","Arjun Patel","Isha Reddy"};String[] departments={"CSE","ECE","CSE","ME","IT"};int[] marks={92,76,88,64,85};for(int i=0;i<names.length;i++){Student s=new Student();s.studentName=names[i];s.department=departments[i];s.email="student"+(i+1)+"@example.test";s.marks=marks[i];s.rollNumber="CF-"+(100+i);s.gender="Not specified";students.save(s);}}};}
}