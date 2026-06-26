package com.skillforge.controller;

import com.skillforge.dto.*;
import com.skillforge.service.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService service) { this.service = service; }

    @GetMapping
    public List<ProjectDTO> getAll() { return service.getAllProjects(); }

    @GetMapping("/{id}")
    public ProjectDTO getById(@PathVariable Long id) { return service.getProjectById(id); }

    @PostMapping
    public ResponseEntity<ProjectDTO> create(@RequestBody ProjectDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createProject(dto));
    }

    @PostMapping("/{projectId}/assign/{employeeId}")
    public ProjectDTO assign(@PathVariable Long projectId, @PathVariable Long employeeId) {
        return service.assignEmployee(projectId, employeeId);
    }

    @DeleteMapping("/{projectId}/remove/{employeeId}")
    public ProjectDTO remove(@PathVariable Long projectId, @PathVariable Long employeeId) {
        return service.removeEmployee(projectId, employeeId);
    }
}
