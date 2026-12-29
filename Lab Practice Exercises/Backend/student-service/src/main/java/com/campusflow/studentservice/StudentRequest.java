package com.campusflow.studentservice;
import jakarta.validation.constraints.*;
public record StudentRequest(@NotBlank String studentName,@NotBlank String department,@NotBlank @Email String email,
@NotNull @Min(0) @Max(100) Integer marks,@Pattern(regexp="^$|[A-Za-z0-9-]{3,24}") String rollNumber,String gender) {}