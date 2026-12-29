package com.campusflow.studentservice;
import java.util.*;import org.springframework.data.jpa.repository.*;import org.springframework.data.repository.query.Param;
public interface StudentRepository extends JpaRepository<Student,Long>{
 List<Student> findByDepartment(String department);
 List<Student> findByStudentName(String studentName);
 List<Student> findByMarksGreaterThan(int marks);
 Optional<Student> findByEmailIgnoreCase(String email);
 List<Student> findByStudentNameContainingIgnoreCase(String studentName);
 @Query("select s from Student s where lower(s.department)=lower(:department) and s.marks>=:minimum order by s.marks desc")
 List<Student> topByDepartment(@Param("department") String department,@Param("minimum") int minimum);
 @Query("select coalesce(avg(s.marks),0) from Student s") Double averageMarks();
}