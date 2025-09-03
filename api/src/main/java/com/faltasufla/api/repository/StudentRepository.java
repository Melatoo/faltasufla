package com.faltasufla.api.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.faltasufla.api.model.Student;

public interface StudentRepository extends MongoRepository<Student, String> {
    
}