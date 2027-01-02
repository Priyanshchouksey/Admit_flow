package com.admit_flow.repository;

import com.admit_flow.entity.ApplicationPreference;
import com.admit_flow.entity.ApplicationPreferenceId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationPreferenceRepository
        extends JpaRepository<ApplicationPreference, ApplicationPreferenceId> {
}