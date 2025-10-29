package com.campusmailroom.controller;

import com.campusmailroom.service.PackageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
public class ReportController {
    @Autowired
    private PackageService packageService;
    
    @GetMapping("/status-summary")
    public ResponseEntity<Map<String, Long>> getStatusSummary() {
        Map<String, Long> summary = packageService.getStatusSummary();
        return ResponseEntity.ok(summary);
    }
}