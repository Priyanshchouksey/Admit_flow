package com.admit_flow.repository;

import com.admit_flow.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    Optional<Application> findByApplicationNo(String applicationNo);
    long countByAcademicYear(Integer academicYear);
}