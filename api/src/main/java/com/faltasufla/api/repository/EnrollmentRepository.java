package com.faltasufla.api.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.faltasufla.api.model.Enrollment;

public interface EnrollmentRepository extends MongoRepository<Enrollment, String> {
    List<Enrollment> findAllByStudentId(String studentId);
}
