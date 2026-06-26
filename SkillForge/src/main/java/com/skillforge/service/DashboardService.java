package com.skillforge.service;

import com.skillforge.dto.*;
import com.skillforge.model.*;
import com.skillforge.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
import java.util.stream.*;

@Service
public class DashboardService {

    private final EmployeeRepository employeeRepo;
    private final ProjectRepository projectRepo;
    private final ProjectService projectService;

    public DashboardService(EmployeeRepository employeeRepo, ProjectRepository projectRepo, ProjectService projectService) {
        this.employeeRepo = employeeRepo;
        this.projectRepo = projectRepo;
        this.projectService = projectService;
    }

    @Transactional(readOnly = true)
    public DashboardDTO getDashboard() {
        List<Employee> emps = employeeRepo.findAll();
        List<Project> projs = projectRepo.findAll();
        DashboardDTO d = new DashboardDTO();

        d.setTotalEmployees(emps.size());
        d.setTotalProjects(projs.size());
        d.setActiveProjects((int) projs.stream().filter(p -> "active".equals(p.getStatus())).count());
        d.setAvgAvailability(emps.isEmpty() ? 0 : (int) emps.stream().mapToInt(Employee::getAvailability).average().orElse(0));

        int totalCerts = 0, activeCerts = 0, expiringCerts = 0;
        Map<String, Integer> skillFreq = new HashMap<>();
        Map<String, Integer> deptDist = new LinkedHashMap<>();
        List<Map<String, Object>> alerts = new ArrayList<>();

        for (Employee e : emps) {
            deptDist.merge(e.getDepartment(), 1, Integer::sum);
            for (Skill s : e.getSkills()) skillFreq.merge(s.getName(), 1, Integer::sum);
            for (Certification c : e.getCertifications()) {
                totalCerts++;
                if ("active".equals(c.getStatus())) activeCerts++;
                if ("expiring".equals(c.getStatus())) { expiringCerts++;
                    Map<String, Object> alert = new HashMap<>();
                    alert.put("certName", c.getName()); alert.put("empName", e.getName());
                    alert.put("expiryDate", c.getExpiryDate()); alert.put("status", c.getStatus());
                    alerts.add(alert);
                }
                if ("expired".equals(c.getStatus())) {
                    Map<String, Object> alert = new HashMap<>();
                    alert.put("certName", c.getName()); alert.put("empName", e.getName());
                    alert.put("expiryDate", c.getExpiryDate()); alert.put("status", c.getStatus());
                    alerts.add(alert);
                }
            }
        }

        d.setTotalCerts(totalCerts);
        d.setActiveCerts(activeCerts);
        d.setExpiringCerts(expiringCerts);
        d.setUniqueSkills(skillFreq.size());
        d.setDeptDistribution(deptDist);
        d.setCertAlerts(alerts);

        LinkedHashMap<String, Integer> top = skillFreq.entrySet().stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed()).limit(8)
            .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (a,b)->a, LinkedHashMap::new));
        d.setTopSkills(top);

        d.setActiveProjectList(projs.stream().filter(p -> "active".equals(p.getStatus())).map(projectService::toDTO).collect(Collectors.toList()));
        return d;
    }
}
