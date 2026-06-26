package com.skillforge.controller;

import com.skillforge.dto.*;
import com.skillforge.service.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) { this.service = service; }

    @GetMapping
    public List<EmployeeDTO> getAll() { return service.getAllEmployees(); }

    @GetMapping("/{id}")
    public EmployeeDTO getById(@PathVariable Long id) { return service.getEmployeeById(id); }

    @PostMapping
    public ResponseEntity<EmployeeDTO> create(@RequestBody EmployeeDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createEmployee(dto));
    }

    @PutMapping("/{id}")
    public EmployeeDTO update(@PathVariable Long id, @RequestBody EmployeeDTO dto) {
        return service.updateEmployee(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteEmployee(id); return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/certifications")
    public EmployeeDTO addCert(@PathVariable Long id, @RequestBody CertDTO cert) {
        return service.addCertification(id, cert);
    }
}
