package com.hms.audit.repo;
import com.hms.audit.model.AuditLog;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface AuditLogRepository extends MongoRepository<AuditLog, String> {}
