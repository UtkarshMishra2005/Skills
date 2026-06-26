package com.skillforge.controller;

import com.skillforge.dto.*;
import com.skillforge.service.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/skillgap")
public class SkillGapController {

    private final SkillGapService service;

    public SkillGapController(SkillGapService service) { this.service = service; }

    @GetMapping("/{projectId}")
    public List<SkillGapDTO> analyze(@PathVariable Long projectId) {
        return service.analyzeGaps(projectId);
    }
}
