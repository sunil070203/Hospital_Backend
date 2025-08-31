package com.hms.doctor.web;
import com.hms.doctor.model.Doctor;
import com.hms.doctor.repo.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/doctors") @RequiredArgsConstructor
public class DoctorController {
  private final DoctorRepository repo;
  @PostMapping public ResponseEntity<?> create(@RequestBody Doctor d){ return ResponseEntity.ok(repo.save(d)); }
  @GetMapping("/{id}") public ResponseEntity<?> byId(@PathVariable Long id){ return ResponseEntity.of(repo.findById(id)); }
  @GetMapping public ResponseEntity<?> page(@RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="10") int size){
    Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
    Page<Doctor> pg = repo.findAll(pageable);
    return ResponseEntity.ok(pg);
  }
}
