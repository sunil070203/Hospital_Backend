package com.hms.appointment.web;
import com.hms.appointment.model.Appointment;
import com.hms.appointment.repo.AppointmentRepository;
import com.hms.common.events.AppointmentCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/appointments") @RequiredArgsConstructor
public class AppointmentController {
  private final AppointmentRepository repo;
  private final KafkaTemplate<String, Object> kafka;
  @PostMapping public ResponseEntity<?> create(@RequestBody Appointment a){
    Appointment saved = repo.save(a);
    kafka.send("appointments.created", new AppointmentCreatedEvent(saved.getId(), saved.getPatientId(), saved.getDoctorId(), saved.getScheduledAt()));
    return ResponseEntity.ok(saved);
  }
  @GetMapping("/{id}") public ResponseEntity<?> byId(@PathVariable Long id){ return ResponseEntity.of(repo.findById(id)); }
  @GetMapping public ResponseEntity<?> page(@RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="10") int size){
    Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
    Page<Appointment> pg = repo.findAll(pageable);
    return ResponseEntity.ok(pg);
  }
}
