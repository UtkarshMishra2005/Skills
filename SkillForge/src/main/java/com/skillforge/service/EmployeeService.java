package com.skillforge.service;

import com.skillforge.dto.*;
import com.skillforge.model.*;
import com.skillforge.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
import java.util.stream.*;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepo;
    

    public EmployeeService(EmployeeRepository employeeRepo, ProjectRepository projectRepo) {
        this.employeeRepo = employeeRepo;
    }

    @Transactional(readOnly = true)
    public List<EmployeeDTO> getAllEmployees() {
        return employeeRepo.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public EmployeeDTO getEmployeeById(Long id) {
        Employee emp = employeeRepo.findById(id).orElseThrow(() -> new RuntimeException("Employee not found: " + id));
        return toDTO(emp);
    }

    @Transactional
    public EmployeeDTO createEmployee(EmployeeDTO dto) {
        Employee emp = new Employee();
        emp.setName(dto.getName());
        emp.setEmail(dto.getEmail());
        emp.setDepartment(dto.getDepartment());
        emp.setTitle(dto.getTitle());
        emp.setLocation(dto.getLocation());
        emp.setAvailability(dto.getAvailability());
        emp.setJoinDate(dto.getJoinDate());
        emp.setBio(dto.getBio());

        if (dto.getSkills() != null) {
            for (SkillDTO s : dto.getSkills()) {
                Skill skill = new Skill();
                skill.setName(s.getName());
                skill.setProficiency(s.getProficiency());
                skill.setCategory(s.getCategory());
                skill.setEmployee(emp);
                emp.getSkills().add(skill);
            }
        }

        if (dto.getCertifications() != null) {
            for (CertDTO c : dto.getCertifications()) {
                Certification cert = new Certification();
                cert.setName(c.getName());
                cert.setIssuer(c.getIssuer());
                cert.setDateObtained(c.getDateObtained());
                cert.setExpiryDate(c.getExpiryDate());
                cert.setStatus(c.getStatus());
                cert.setEmployee(emp);
                emp.getCertifications().add(cert);
            }
        }

        Employee saved = employeeRepo.save(emp);
        return toDTO(saved);
    }

    @Transactional
    public EmployeeDTO updateEmployee(Long id, EmployeeDTO dto) {
        Employee emp = employeeRepo.findById(id).orElseThrow(() -> new RuntimeException("Employee not found: " + id));
        emp.setName(dto.getName());
        emp.setEmail(dto.getEmail());
        emp.setDepartment(dto.getDepartment());
        emp.setTitle(dto.getTitle());
        emp.setLocation(dto.getLocation());
        emp.setAvailability(dto.getAvailability());
        emp.setJoinDate(dto.getJoinDate());
        emp.setBio(dto.getBio());

        emp.getSkills().clear();
        if (dto.getSkills() != null) {
            for (SkillDTO s : dto.getSkills()) {
                Skill skill = new Skill();
                skill.setName(s.getName());
                skill.setProficiency(s.getProficiency());
                skill.setCategory(s.getCategory());
                skill.setEmployee(emp);
                emp.getSkills().add(skill);
            }
        }

        emp.getCertifications().clear();
        if (dto.getCertifications() != null) {
            for (CertDTO c : dto.getCertifications()) {
                Certification cert = new Certification();
                cert.setName(c.getName());
                cert.setIssuer(c.getIssuer());
                cert.setDateObtained(c.getDateObtained());
                cert.setExpiryDate(c.getExpiryDate());
                cert.setStatus(c.getStatus());
                cert.setEmployee(emp);
                emp.getCertifications().add(cert);
            }
        }

        Employee saved = employeeRepo.save(emp);
        return toDTO(saved);
    }

    @Transactional
    public void deleteEmployee(Long id) {
        employeeRepo.deleteById(id);
    }

    @Transactional
    public EmployeeDTO addCertification(Long empId, CertDTO certDto) {
        Employee emp = employeeRepo.findById(empId).orElseThrow(() -> new RuntimeException("Employee not found"));
        Certification cert = new Certification();
        cert.setName(certDto.getName());
        cert.setIssuer(certDto.getIssuer());
        cert.setDateObtained(certDto.getDateObtained());
        cert.setExpiryDate(certDto.getExpiryDate());
        cert.setStatus(certDto.getStatus());
        cert.setEmployee(emp);
        emp.getCertifications().add(cert);
        return toDTO(employeeRepo.save(emp));
    }

    public EmployeeDTO toDTO(Employee emp) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(emp.getId());
        dto.setName(emp.getName());
        dto.setEmail(emp.getEmail());
        dto.setDepartment(emp.getDepartment());
        dto.setTitle(emp.getTitle());
        dto.setLocation(emp.getLocation());
        dto.setAvailability(emp.getAvailability());
        dto.setJoinDate(emp.getJoinDate());
        dto.setBio(emp.getBio());

        dto.setSkills(emp.getSkills().stream().map(s -> new SkillDTO(s.getName(), s.getProficiency(), s.getCategory())).collect(Collectors.toList()));
        dto.setCertifications(emp.getCertifications().stream().map(c -> new CertDTO(c.getName(), c.getIssuer(), c.getDateObtained(), c.getExpiryDate(), c.getStatus())).collect(Collectors.toList()));
        dto.setProjectIds(emp.getProjectIds());
        return dto;
    }
}
