package com.skillforge.controller;

import com.skillforge.dto.*;
import com.skillforge.service.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService service;

    public DashboardController(DashboardService service) { this.service = service; }

    @GetMapping
    public DashboardDTO get() { return service.getDashboard(); }
}
