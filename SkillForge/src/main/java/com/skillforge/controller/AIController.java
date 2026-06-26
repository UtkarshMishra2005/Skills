package com.skillforge.controller;

import com.skillforge.dto.*;
import com.skillforge.service.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    private final AIRecommendationService service;

    public AIController(AIRecommendationService service) { this.service = service; }

    @GetMapping("/recommend/{projectId}")
    public List<RecommendationDTO> recommend(@PathVariable Long projectId) {
        return service.getRecommendations(projectId);
    }
}
