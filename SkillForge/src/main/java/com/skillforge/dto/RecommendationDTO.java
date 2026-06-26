package com.skillforge.dto;

import lombok.*;
import java.util.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class RecommendationDTO {
    private Long employeeId;
    private String employeeName;
    private String title;
    private String department;
    private String location;
    private int availability;
    private int score;
    private int matchedSkills;
    private int totalRequired;
    private int skillCoverage;
    private int avgProficiency;
    private boolean onTeam;
    private List<Map<String, Object>> skillDetails = new ArrayList<>();
}
