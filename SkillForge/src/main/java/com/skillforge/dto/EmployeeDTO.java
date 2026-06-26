package com.skillforge.dto;

import lombok.*;
import java.util.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class EmployeeDTO {
    private Long id;
    private String name;
    private String email;
    private String department;
    private String title;
    private String location;
    private int availability;
    private String joinDate;
    private String bio;
    private List<SkillDTO> skills = new ArrayList<>();
    private List<CertDTO> certifications = new ArrayList<>();
    private List<Long> projectIds = new ArrayList<>();
}
