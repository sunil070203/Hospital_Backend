package com.hms.billing.repo;
import com.hms.billing.model.Bill;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BillRepository extends JpaRepository<Bill, Long> {}
