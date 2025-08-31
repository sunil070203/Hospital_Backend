package com.hms.billing.web;
import com.hms.billing.model.Bill;
import com.hms.billing.repo.BillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/billing") @RequiredArgsConstructor
public class BillController {
  private final BillRepository repo;
  @PostMapping public ResponseEntity<?> create(@RequestBody Bill b){ return ResponseEntity.ok(repo.save(b)); }
  @PostMapping("/{id}/pay") public ResponseEntity<?> pay(@PathVariable Long id){
    return repo.findById(id).map(b -> { b.setStatus("PAID"); return ResponseEntity.ok(repo.save(b)); })
      .orElse(ResponseEntity.notFound().build());
  }
  @GetMapping public ResponseEntity<?> page(@RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="10") int size){
    Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
    Page<Bill> pg = repo.findAll(pageable);
    return ResponseEntity.ok(pg);
  }
}
