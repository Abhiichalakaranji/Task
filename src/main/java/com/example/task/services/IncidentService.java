package com.example.task.services;

import com.example.task.dto.IncidentRequest;
import com.example.task.dto.IncidentResponse;
import com.example.task.entity.Incident;
import com.example.task.entity.Severity;
import com.example.task.entity.Status;
import com.example.task.error.ResourceNotFoundException;
import com.example.task.repository.IncidentRepository;
import com.example.task.specification.IncidentSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class IncidentService {

    private final IncidentRepository repository;

    public IncidentResponse create(IncidentRequest request) {

        Incident incident = Incident.builder()
                .title(request.getTitle())
                .service(request.getService())
                .severity(request.getSeverity())
                .status(Status.OPEN)
                .owner(request.getOwner())
                .summary(request.getSummary())
                .build();

        return mapToResponse(repository.save(incident));
    }

    public Page<IncidentResponse> getAll(
            Status status,
            Severity severity,
            String search,
            int page,
            int size,
            String sortBy,
            String order
    ) {

        Sort sort = order.equalsIgnoreCase("asc") ?
                Sort.by(sortBy).ascending() :
                Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Specification<Incident> spec =
                IncidentSpecification.filter(status, severity, search);

        return repository.findAll(spec, pageable)
                .map(this::mapToResponse);
    }

    public IncidentResponse getById(Long id) {
        Incident incident = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Incident not found"));
        return mapToResponse(incident);
    }

    public IncidentResponse updateStatus(Long id, Status status) {
        Incident incident = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Incident not found"));

        incident.setStatus(status);
        return mapToResponse(repository.save(incident));
    }

    private IncidentResponse mapToResponse(Incident incident) {
        return IncidentResponse.builder()
                .id(incident.getId())
                .title(incident.getTitle())
                .service(incident.getService())
                .severity(incident.getSeverity())
                .status(incident.getStatus())
                .owner(incident.getOwner())
                .summary(incident.getSummary())
                .createdAt(incident.getCreatedAt())
                .build();
    }
}
