package com.example.placementtracker;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Integer> {

    List<JobApplication> findByStatus(String status);

    @Query("SELECT new com.example.placementtracker.StatusCount(a.status, COUNT(a)) FROM JobApplication a GROUP BY a.status")
    List<StatusCount> countByStatus();
}