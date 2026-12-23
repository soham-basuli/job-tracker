package com.sohambasuli.job_tracker;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/applications")
public class JobApplicationController {
    private final JobApplicationRepository repository;

    public JobApplicationController(JobApplicationRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<JobApplication> list() {
        return repository.findAll();
    }

    @PostMapping
    public JobApplication add(@Valid @RequestBody JobApplication application) {
        application.setId(null);
        return repository.save(application);
    }

    @PutMapping("/{id}")
    public JobApplication update(@PathVariable Long id,
                                 @Valid @RequestBody JobApplication application) {
        checkExists(id);
        application.setId(id);
        return repository.save(application);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        checkExists(id);
        repository.deleteById(id);
    }

    private void checkExists(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
}