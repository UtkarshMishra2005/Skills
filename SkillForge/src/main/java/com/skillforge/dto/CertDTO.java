package com.skillforge.dto;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class CertDTO {
    private String name;
    private String issuer;
    private String dateObtained;
    private String expiryDate;
    private String status;
}
