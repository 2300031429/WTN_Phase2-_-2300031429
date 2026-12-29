package com.campusflow.marksservice;
import jakarta.persistence.*;import jakarta.validation.constraints.*;
@Entity @Table(name="marks") public class Mark {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @NotNull @Positive public Long studentId; @NotNull @Positive public Long courseId; @Min(0) @Max(100) public int score;
 public Mark(){}
}