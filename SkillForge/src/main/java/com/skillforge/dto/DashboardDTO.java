package com.skillforge.dto;

import lombok.*;
import java.util.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class DashboardDTO {
    private int totalEmployees;
    private int activeProjects;
    private int totalProjects;
    private int totalCerts;
    private int activeCerts;
    private int expiringCerts;
    private int avgAvailability;
    private int uniqueSkills;
    private Map<String, Integer> topSkills = new LinkedHashMap<>();
    private Map<String, Integer> deptDistribution = new LinkedHashMap<>();
    private List<ProjectDTO> activeProjectList = new ArrayList<>();
    private List<Map<String, Object>> certAlerts = new ArrayList<>();
}
