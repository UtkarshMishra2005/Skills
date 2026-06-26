package com.skillforge.dto;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class SkillDTO {
    private String name;
    private int proficiency;
    private String category;
}
