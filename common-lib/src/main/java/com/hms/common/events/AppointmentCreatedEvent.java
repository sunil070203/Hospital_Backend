package com.hms.common.events;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data @NoArgsConstructor @AllArgsConstructor
public class AppointmentCreatedEvent {
  private Long appointmentId;
  private Long patientId;
  private Long doctorId;
  private LocalDateTime scheduledAt;
}
