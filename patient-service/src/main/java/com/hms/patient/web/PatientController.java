package com.hms.patient.web;
import com.hms.common.web.PageResponse;
import com.hms.patient.model.Patient;
import com.hms.patient.repo.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/patients") @RequiredArgsConstructor
public class PatientController {
  private final PatientRepository repo;
  @PostMapping public ResponseEntity<?> create(@RequestBody Patient p){ return ResponseEntity.ok(repo.save(p)); }
  @GetMapping("/{id}") public ResponseEntity<?> byId(@PathVariable Long id){ return ResponseEntity.of(repo.findById(id)); }
  @GetMapping public ResponseEntity<?> page(@RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="10") int size){
    Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
    Page<Patient> pg = repo.findAll(pageable);
    return ResponseEntity.ok(new PageResponse<>(pg.getContent(), pg.getTotalElements(), pg.getTotalPages(), page, size));
  }
}
