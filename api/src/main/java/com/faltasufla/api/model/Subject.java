package com.faltasufla.api.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Document(collection = "subjects")
public class Subject {
    @Id
    private String id;
    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Code is required")
    private String code;

    @NotBlank(message = "Credits is required")
    private Integer credits;

    private Integer maximumAbsences = credits * 2;
}
