package com.hms.billing.model;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name="bills")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Bill {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;
  private Long appointmentId;
  private Long patientId;
  private BigDecimal amount;
  private String status; // PENDING, PAID, CANCELLED
  private LocalDateTime createdAt;
  @PrePersist void onCreate(){ createdAt = LocalDateTime.now(); if (status==null) status="PENDING"; }
}
