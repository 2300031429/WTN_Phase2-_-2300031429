package com.campusflow.monolith;
import jakarta.persistence.*;import java.util.*;
@Entity @Table(name="students") public class Student {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long studentId;
 public String studentName;public String department;
 @Column(unique=true,nullable=false) public String email;
 public int marks;public String rollNumber;public String gender;
 @OneToOne(cascade=CascadeType.ALL,orphanRemoval=true,fetch=FetchType.EAGER) public Address address;
 @ManyToOne @com.fasterxml.jackson.annotation.JsonIgnore public Department academicDepartment;
 @ManyToMany(fetch=FetchType.EAGER) @JoinTable(name="student_courses",joinColumns=@JoinColumn(name="student_id"),inverseJoinColumns=@JoinColumn(name="course_id")) public Set<Course> courses=new LinkedHashSet<>();
 public Student() {}
}