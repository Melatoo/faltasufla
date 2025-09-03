package com.faltasufla.api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.faltasufla.api.model.Enrollment;
import com.faltasufla.api.repository.EnrollmentRepository;
import java.util.List;
import java.util.Optional;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    public Enrollment createEnrollment(Enrollment enrollment) {
        return enrollmentRepository.save(enrollment);
    }

    public Optional<Enrollment> getEnrollmentById(String id) {
        return enrollmentRepository.findById(id);
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public List<Enrollment> getEnrollmentsByStudentId(String studentId) {
        return enrollmentRepository.findAllByStudentId(studentId);
    }

    public Optional<Enrollment> patchEnrollmentAbsences(String id, int absences) {
        return enrollmentRepository.findById(id).map(enrollment -> {
            enrollment.setAbsences(absences);
            return enrollmentRepository.save(enrollment);
        });
    }

    public boolean deleteEnrollment(String id) {
        return enrollmentRepository.findById(id).map(enrollment -> {
            enrollmentRepository.delete(enrollment);
            return true;
        }).orElse(false);
    }
}