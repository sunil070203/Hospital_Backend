package com.hms.audit.messaging;
import com.hms.audit.model.AuditLog;
import com.hms.audit.repo.AuditLogRepository;
import com.hms.common.audit.AuditEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
@Component @RequiredArgsConstructor
public class AuditListener {
  private final AuditLogRepository repo;
  @KafkaListener(topics="audit.events", groupId="audit")
  public void onAudit(AuditEvent e){ repo.save(AuditLog.builder().service(e.getService()).user(e.getUser()).action(e.getAction()).resource(e.getResource()).at(e.getAt()).ip(e.getIp()).build()); }
}
