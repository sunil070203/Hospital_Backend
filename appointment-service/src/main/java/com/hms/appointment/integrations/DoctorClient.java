package com.hms.appointment.integrations;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.ResponseEntity;
@FeignClient(name="doctor-service")
public interface DoctorClient {
  @GetMapping("/doctors/{id}")
  ResponseEntity<String> byId(@PathVariable("id") Long id);
}
