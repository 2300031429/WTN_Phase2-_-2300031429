package com.campusflow.courseservice;
import jakarta.persistence.*;import jakarta.validation.constraints.*;
@Entity @Table(name="courses") public class Course {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @NotBlank public String courseCode; @NotBlank public String courseName; @Min(1) @Max(10) public int credits;
 public Course(){}
}