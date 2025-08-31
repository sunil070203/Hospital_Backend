package com.hms.billing.messaging;
import com.hms.billing.model.Bill;
import com.hms.billing.repo.BillRepository;
import com.hms.common.events.AppointmentCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
@Component @RequiredArgsConstructor
public class AppointmentCreatedListener {
  private final BillRepository repo;
  @KafkaListener(topics="appointments.created", groupId="billing")
  public void onCreated(AppointmentCreatedEvent e){
    // simple default amount
    repo.save(Bill.builder()
      .appointmentId(e.getAppointmentId())
      .patientId(e.getPatientId())
      .amount(new BigDecimal("500.00"))
      .status("PENDING")
      .build());
  }
}
