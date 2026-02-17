package com.example.task.dto;

import com.example.task.entity.Severity;
import com.example.task.entity.Status;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class IncidentResponse {

    private Long id;
    private String title;
    private String service;
    private Severity severity;
    private Status status;
    private String owner;
    private String summary;
    private LocalDateTime createdAt;
}

