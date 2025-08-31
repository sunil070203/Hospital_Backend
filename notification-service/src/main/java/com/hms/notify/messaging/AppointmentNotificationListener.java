package com.hms.notify.messaging;
import com.hms.common.events.AppointmentCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
@Component
public class AppointmentNotificationListener {
  @KafkaListener(topics="appointments.created", groupId="notification")
  public void onCreated(AppointmentCreatedEvent e){
    System.out.println("[Notification] SMS/Email sent for appointment " + e.getAppointmentId()
      + " to patient " + e.getPatientId());
  }
}
