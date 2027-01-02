package com.admit_flow.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "application_preference")
public class ApplicationPreference {

    @EmbeddedId
    private ApplicationPreferenceId id;

    @ManyToOne
    @MapsId("applicationId")
    @JoinColumn(name = "application_id")
    private Application application;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    public ApplicationPreference() {
    }

    public ApplicationPreferenceId getId() { return id; }
    public void setId(ApplicationPreferenceId id) { this.id = id; }
    public Application getApplication() { return application; }
    public void setApplication(Application application) { this.application = application; }
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
}