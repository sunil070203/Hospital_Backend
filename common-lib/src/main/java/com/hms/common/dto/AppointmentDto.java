package com.hms.common.dto;
import java.time.LocalDateTime;
import lombok.Data;
@Data
public class AppointmentDto {
  private Long id;
  private Long patientId;
  private Long doctorId;
  private LocalDateTime scheduledAt;
  private String status; // CREATED, CONFIRMED, CANCELLED, COMPLETED
}
