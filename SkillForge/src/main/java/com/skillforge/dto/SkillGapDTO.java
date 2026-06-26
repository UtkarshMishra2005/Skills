package com.skillforge.dto;

import lombok.*;
import java.util.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class SkillGapDTO {
    private String skill;
    private int required;
    private int maxInTeam;
    private int avgInTeam;
    private int gap;
    private int coverage;
    private String status; // covered, partial, gap
    private List<Map<String, Object>> teamSkills = new ArrayList<>();
}
