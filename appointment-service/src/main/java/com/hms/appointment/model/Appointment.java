package com.hms.appointment.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
@Entity @Table(name="appointments")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Appointment {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;
  private Long patientId;
  private Long doctorId;
  private LocalDateTime scheduledAt;
  private String status; // CREATED, CONFIRMED, CANCELLED, COMPLETED
  private LocalDateTime createdAt;
  @PrePersist void onCreate(){ createdAt = LocalDateTime.now(); if (status==null) status="CREATED"; }
}
