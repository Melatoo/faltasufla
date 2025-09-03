package com.faltasufla.api.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Document(collection = "enrollments")
public class Enrollment {
    
    @Id
    private String id;
    @NotBlank(message = "Student ID is required")
    private String studentId;
    @NotBlank(message = "Subject ID is required")
    private String subjectId;
    private Integer absences = 0;
}
