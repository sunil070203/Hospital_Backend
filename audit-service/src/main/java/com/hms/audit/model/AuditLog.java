package com.hms.audit.model;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;
@Document("audit_logs")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class AuditLog {
  @Id private String id;
  private String service;
  private String user;
  private String action;
  private String resource;
  private Instant at;
  private String ip;
}
