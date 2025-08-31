package com.hms.records.model;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;
@Document("medical_records")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class MedicalRecord {
  @Id private String id;
  private Long patientId;
  private Long doctorId;
  private String notes;
  private String prescription;
  private Instant createdAt;
}
