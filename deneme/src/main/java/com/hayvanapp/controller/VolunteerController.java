package com.hayvanapp.controller;

import com.hayvanapp.entity.Volunteer;
import com.hayvanapp.service.VolunteerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/volunteers")
public class VolunteerController {

    @Autowired
    private VolunteerService service;

    @PostMapping
    public ResponseEntity<Volunteer> create(@RequestBody Volunteer volunteer) {
        return ResponseEntity.ok(service.save(volunteer));
    }

    @GetMapping
    public ResponseEntity<List<Volunteer>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }
}
