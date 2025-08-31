package com.hms.records.repo;
import com.hms.records.model.MedicalRecord;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
public interface MedicalRecordRepository extends MongoRepository<MedicalRecord, String> {
  List<MedicalRecord> findByPatientId(Long patientId);
}
