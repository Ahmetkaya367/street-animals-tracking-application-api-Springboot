package com.hayvanapp.service;

import com.hayvanapp.entity.AnimalReport;
import com.hayvanapp.repository.AnimalReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnimalReportService {

    @Autowired
    private AnimalReportRepository repository;

    public AnimalReport save(AnimalReport report) {
        return repository.save(report);
    }

    public List<AnimalReport> findAll() {
        return repository.findAll();
    }

    public AnimalReport update(Long id, AnimalReport updatedReport) {
        return repository.findById(id).map(report -> {
            report.setDescription(updatedReport.getDescription());
            report.setLatitude(updatedReport.getLatitude());
            report.setLongitude(updatedReport.getLongitude());
            return repository.save(report);
        }).orElseThrow(() -> new RuntimeException("Report not found"));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
