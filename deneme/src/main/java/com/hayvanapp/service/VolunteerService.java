package com.hayvanapp.service;

import com.hayvanapp.entity.Volunteer;
import com.hayvanapp.repository.VolunteerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VolunteerService {

    @Autowired
    private VolunteerRepository repository;

    public Volunteer save(Volunteer volunteer) {
        return repository.save(volunteer);
    }

    public List<Volunteer> findAll() {
        return repository.findAll();
    }
}
