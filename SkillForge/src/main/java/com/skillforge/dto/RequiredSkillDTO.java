package com.skillforge.dto;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class RequiredSkillDTO {
    private String name;
    private int minProficiency;
}
