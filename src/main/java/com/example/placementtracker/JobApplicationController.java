package com.example.placementtracker;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import jakarta.validation.Valid;

@RestController
public class JobApplicationController {
    private final JobApplicationRepository repository;

    public JobApplicationController(JobApplicationRepository repository) {
        this.repository = repository;
    }

       @GetMapping("/applications")
    public List<JobApplication> getAll(@RequestParam(required = false) String status) {
        if (status == null) {
            return repository.findAll();
        }
        return repository.findByStatus(status);
    }

    @GetMapping("/applications/summary")
    public List<StatusCount> summary() {
        return repository.countByStatus();
    }

    @PostMapping("/applications")
    public JobApplication add(@Valid @RequestBody JobApplication application) {
        application.setId(null);
        return repository.save(application);
    }

    @PutMapping("/applications/{id}")
    public JobApplication update(@PathVariable Integer id,@Valid  @RequestBody JobApplication details) {
        JobApplication existing = findOrThrow(id);
        existing.setCompany(details.getCompany());
        existing.setRole(details.getRole());
        existing.setStatus(details.getStatus());
        return repository.save(existing);
    }

    @DeleteMapping("/applications/{id}")
    public String delete(@PathVariable Integer id) {
        repository.delete(findOrThrow(id));
        return "Application " + id + " deleted";
    }

    private JobApplication findOrThrow(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Application not found"));
    }
}