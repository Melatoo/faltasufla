package com.faltasufla.api.service;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;

import com.faltasufla.api.model.Subject;
import com.faltasufla.api.repository.SubjectRepository;

public class SubjectService {
    @Autowired
    private SubjectRepository subjectRepository;

    public Subject createSubject(Subject subject) {
        return subjectRepository.save(subject);
    }

    public Optional<Subject> getSubject(String id) {
        return subjectRepository.findById(id);
    }

    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    public Optional<Subject> updateSubject(String id, String newName) {
        return subjectRepository.findById(id).map(subject -> {
            subject.setName(newName);
            return subjectRepository.save(subject);
        });
    }

    public boolean deleteSubject(String id) {
        return subjectRepository.findById(id).map(subject -> {
            subjectRepository.delete(subject);
            return true;
        }).orElse(false);
    }

}
