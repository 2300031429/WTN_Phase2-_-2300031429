package com.campusflow.marksservice;
import jakarta.persistence.*;@Entity public class Notification {@Id public String eventId;public Long studentId;public String message;public String receivedAt;}