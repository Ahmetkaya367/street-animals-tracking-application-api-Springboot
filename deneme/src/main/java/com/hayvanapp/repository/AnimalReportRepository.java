package com.hayvanapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hayvanapp.entity.AnimalReport;

public interface AnimalReportRepository extends JpaRepository<AnimalReport, Long> {
}
