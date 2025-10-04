package com.hayvanapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hayvanapp.entity.AnimalReport;
import com.hayvanapp.service.AnimalReportService;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class AnimalReportController {

    @Autowired
    private AnimalReportService service;

    @PostMapping
    public ResponseEntity<AnimalReport> create(@RequestBody AnimalReport report) {
        return ResponseEntity.ok(service.save(report));
    }

    @GetMapping
    public ResponseEntity<List<AnimalReport>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }
}
