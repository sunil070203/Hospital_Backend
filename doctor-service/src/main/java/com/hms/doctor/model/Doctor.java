package com.hms.doctor.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
@Entity @Table(name="doctors")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Doctor {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;
  private String name;
  private String specialty;
  private String email;
  private boolean active = true;
  private LocalDateTime createdAt;
  @PrePersist void onCreate(){ createdAt = LocalDateTime.now(); }
}
