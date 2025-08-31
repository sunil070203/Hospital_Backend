package com.hms.records.web;
import com.hms.records.model.MedicalRecord;
import com.hms.records.repo.MedicalRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.List;
@RestController @RequestMapping("/records") @RequiredArgsConstructor
public class RecordsController {
  private final MedicalRecordRepository repo;
  @PostMapping public ResponseEntity<?> add(@RequestBody MedicalRecord m){ m.setCreatedAt(Instant.now()); return ResponseEntity.ok(repo.save(m)); }
  @GetMapping("/patient/{pid}") public List<MedicalRecord> byPatient(@PathVariable("pid") Long pid){ return repo.findByPatientId(pid); }
}
