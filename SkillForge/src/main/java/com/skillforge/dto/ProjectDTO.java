package com.skillforge.dto;

import lombok.*;
import java.util.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class ProjectDTO {
    private Long id;
    private String name;
    private String description;
    private String status;
    private String priority;
    private String budget;
    private String startDate;
    private String endDate;
    private List<RequiredSkillDTO> requiredSkills = new ArrayList<>();
    private List<Long> teamMemberIds = new ArrayList<>();
}
