package com.campusflow.studentservice;
import jakarta.persistence.*;import java.util.*;
@Entity @Table(name="students") public class Student {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long studentId;
 public String studentName;public String department;
 @Column(unique=true,nullable=false) public String email;
 public int marks;public String rollNumber;public String gender;
 public Student() {}
}