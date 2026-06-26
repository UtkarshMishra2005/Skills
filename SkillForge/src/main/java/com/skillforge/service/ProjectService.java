package com.skillforge.service;

import com.skillforge.dto.*;
import com.skillforge.model.*;
import com.skillforge.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
import java.util.stream.*;

@Service
public class ProjectService {

    private final ProjectRepository projectRepo;
    private final EmployeeRepository employeeRepo;

    public ProjectService(ProjectRepository projectRepo, EmployeeRepository employeeRepo) {
        this.projectRepo = projectRepo;
        this.employeeRepo = employeeRepo;
    }

    @Transactional(readOnly = true)
    public List<ProjectDTO> getAllProjects() {
        return projectRepo.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ProjectDTO getProjectById(Long id) {
        return toDTO(projectRepo.findById(id).orElseThrow(() -> new RuntimeException("Project not found")));
    }

    @Transactional
    public ProjectDTO createProject(ProjectDTO dto) {
        Project proj = new Project();
        proj.setName(dto.getName());
        proj.setDescription(dto.getDescription());
        proj.setStatus(dto.getStatus());
        proj.setPriority(dto.getPriority());
        proj.setBudget(dto.getBudget());
        proj.setStartDate(dto.getStartDate());
        proj.setEndDate(dto.getEndDate());

        if (dto.getRequiredSkills() != null) {
            for (RequiredSkillDTO rs : dto.getRequiredSkills()) {
                RequiredSkill skill = new RequiredSkill();
                skill.setName(rs.getName());
                skill.setMinProficiency(rs.getMinProficiency());
                skill.setProject(proj);
                proj.getRequiredSkills().add(skill);
            }
        }

        if (dto.getTeamMemberIds() != null) {
            for (Long eid : dto.getTeamMemberIds()) {
                employeeRepo.findById(eid).ifPresent(e -> proj.getEmployees().add(e));
            }
        }

        return toDTO(projectRepo.save(proj));
    }

    @Transactional
    public ProjectDTO assignEmployee(Long projectId, Long employeeId) {
        Project proj = projectRepo.findById(projectId).orElseThrow(() -> new RuntimeException("Project not found"));
        Employee emp = employeeRepo.findById(employeeId).orElseThrow(() -> new RuntimeException("Employee not found"));
        if (!proj.getEmployees().contains(emp)) {
            proj.getEmployees().add(emp);
            projectRepo.save(proj);
        }
        return toDTO(proj);
    }

    @Transactional
    public ProjectDTO removeEmployee(Long projectId, Long employeeId) {
        Project proj = projectRepo.findById(projectId).orElseThrow(() -> new RuntimeException("Project not found"));
        proj.getEmployees().removeIf(e -> e.getId().equals(employeeId));
        projectRepo.save(proj);
        return toDTO(proj);
    }

    public ProjectDTO toDTO(Project p) {
        ProjectDTO dto = new ProjectDTO();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setDescription(p.getDescription());
        dto.setStatus(p.getStatus());
        dto.setPriority(p.getPriority());
        dto.setBudget(p.getBudget());
        dto.setStartDate(p.getStartDate());
        dto.setEndDate(p.getEndDate());
        dto.setRequiredSkills(p.getRequiredSkills().stream().map(r -> new RequiredSkillDTO(r.getName(), r.getMinProficiency())).collect(Collectors.toList()));
        dto.setTeamMemberIds(p.getTeamMemberIds());
        return dto;
    }
}
