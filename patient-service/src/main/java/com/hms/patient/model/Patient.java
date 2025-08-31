package com.hms.patient.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
@Entity @Table(name="patients")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Patient {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;
  private String name;
  private String email;
  private String phone;
  private LocalDateTime createdAt;
  @PrePersist void onCreate(){ createdAt = LocalDateTime.now(); }
}
