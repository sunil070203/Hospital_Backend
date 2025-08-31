package com.hms.common.audit;
import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data @NoArgsConstructor @AllArgsConstructor
public class AuditEvent {
  private String service;
  private String user;
  private String action;
  private String resource;
  private Instant at;
  private String ip;
}
