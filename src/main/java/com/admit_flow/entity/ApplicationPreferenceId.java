package com.admit_flow.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ApplicationPreferenceId implements Serializable {

    @Column(name = "application_id")
    private Long applicationId;

    @Column(name = "preference_no")
    private Integer preferenceNo;

    public ApplicationPreferenceId() {
    }

    public ApplicationPreferenceId(Long applicationId, Integer preferenceNo) {
        this.applicationId = applicationId;
        this.preferenceNo = preferenceNo;
    }

    public Long getApplicationId() { return applicationId; }
    public Integer getPreferenceNo() { return preferenceNo; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ApplicationPreferenceId)) return false;
        ApplicationPreferenceId that = (ApplicationPreferenceId) o;
        return Objects.equals(applicationId, that.applicationId)
            && Objects.equals(preferenceNo, that.preferenceNo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(applicationId, preferenceNo);
    }
}