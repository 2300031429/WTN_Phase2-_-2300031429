package com.campusflow.monolith;
import jakarta.persistence.*;import jakarta.validation.constraints.*;
@Entity public class Address {@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @NotBlank public String city;@NotBlank public String street;public String postalCode;}