package com.example.task.dto;

import com.example.task.entity.Severity;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class IncidentRequest {

    @NotBlank
    private String title;

    @NotBlank
    private String service;

    private Severity severity;
    private String owner;
    private String summary;
}

