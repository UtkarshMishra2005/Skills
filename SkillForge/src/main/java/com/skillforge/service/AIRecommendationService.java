package com.skillforge.service;

import com.skillforge.dto.*;
import com.skillforge.model.*;
import com.skillforge.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
import java.util.stream.*;

@Service
public class AIRecommendationService {

    private final EmployeeRepository employeeRepo;
    private final ProjectRepository projectRepo;

    public AIRecommendationService(EmployeeRepository employeeRepo, ProjectRepository projectRepo) {
        this.employeeRepo = employeeRepo;
        this.projectRepo = projectRepo;
    }

    @Transactional(readOnly = true)
    public List<RecommendationDTO> getRecommendations(Long projectId) {
        Project project = projectRepo.findById(projectId).orElseThrow(() -> new RuntimeException("Project not found"));
        List<Employee> allEmployees = employeeRepo.findAll();
        Set<Long> teamIds = project.getEmployees().stream().map(Employee::getId).collect(Collectors.toSet());

        return allEmployees.stream().map(emp -> calculateScore(emp, project, teamIds))
            .sorted(Comparator.comparingInt(RecommendationDTO::getScore).reversed())
            .collect(Collectors.toList());
    }

    private RecommendationDTO calculateScore(Employee emp, Project project, Set<Long> teamIds) {
        RecommendationDTO rec = new RecommendationDTO();
        rec.setEmployeeId(emp.getId());
        rec.setEmployeeName(emp.getName());
        rec.setTitle(emp.getTitle());
        rec.setDepartment(emp.getDepartment());
        rec.setLocation(emp.getLocation());
        rec.setAvailability(emp.getAvailability());
        rec.setOnTeam(teamIds.contains(emp.getId()));

        List<RequiredSkill> required = project.getRequiredSkills();
        int totalRequired = required.size();
        int matchedSkills = 0;
        double totalProfScore = 0;
        List<Map<String, Object>> details = new ArrayList<>();

        for (RequiredSkill req : required) {
            Map<String, Object> detail = new HashMap<>();
            detail.put("skill", req.getName());
            detail.put("required", req.getMinProficiency());
            Optional<Skill> empSkill = emp.getSkills().stream().filter(s -> s.getName().equals(req.getName())).findFirst();

            if (empSkill.isPresent()) {
                matchedSkills++;
                int prof = empSkill.get().getProficiency();
                totalProfScore += Math.min((double) prof / req.getMinProficiency(), 1.2) * 100;
                detail.put("has", prof);
                detail.put("met", prof >= req.getMinProficiency());
            } else {
                detail.put("has", 0);
                detail.put("met", false);
            }
            details.add(detail);
        }

        double skillCoverage = totalRequired > 0 ? (double) matchedSkills / totalRequired * 100 : 0;
        double avgProf = matchedSkills > 0 ? totalProfScore / matchedSkills : 0;
        double finalScore = (skillCoverage * 0.4) + (avgProf * 0.35) + (emp.getAvailability() * 0.25);

        rec.setScore((int) Math.min(Math.round(finalScore), 100));
        rec.setMatchedSkills(matchedSkills);
        rec.setTotalRequired(totalRequired);
        rec.setSkillCoverage((int) Math.round(skillCoverage));
        rec.setAvgProficiency((int) Math.round(avgProf));
        rec.setSkillDetails(details);
        return rec;
    }
}
