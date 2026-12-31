package com.admit_flow.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "application")
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "institution_id")
    private Institution institution;

    @ManyToOne
    @JoinColumn(name = "applicant_id")
    private Applicant applicant;

    @Column(name = "academic_year")
    private Integer academicYear;

    @Column(name = "application_no")
    private String applicationNo;

    private String route;

    @Column(name = "qualifying_exam")
    private String qualifyingExam;

    @Column(name = "declared_category")
    private String declaredCategory;

    @Column(name = "effective_category")
    private String effectiveCategory;

    @Column(name = "domicile_state")
    private String domicileState;

    @Column(name = "raw_marks")
    private BigDecimal rawMarks;

    @Column(name = "marks_scale")
    private BigDecimal marksScale;

    @Column(name = "marks_pct")
    private BigDecimal marksPct;

    @Column(name = "maths_marks")
    private Integer mathsMarks;

    @Column(name = "iti_duration_years")
    private Integer itiDurationYears;

    @Column(name = "eligibility_status")
    private String eligibilityStatus;

    private String status;
    private String source;

    @Column(name = "historical_status")
    private String historicalStatus;

    @Column(name = "submitted_at")
    private LocalDateTime submittedAt;

    public Application() {
    }

    public Long getId() { return id; }
    public Institution getInstitution() { return institution; }
    public void setInstitution(Institution institution) { this.institution = institution; }
    public Applicant getApplicant() { return applicant; }
    public void setApplicant(Applicant applicant) { this.applicant = applicant; }
    public Integer getAcademicYear() { return academicYear; }
    public void setAcademicYear(Integer academicYear) { this.academicYear = academicYear; }
    public String getApplicationNo() { return applicationNo; }
    public void setApplicationNo(String applicationNo) { this.applicationNo = applicationNo; }
    public String getRoute() { return route; }
    public void setRoute(String route) { this.route = route; }
    public String getQualifyingExam() { return qualifyingExam; }
    public void setQualifyingExam(String qualifyingExam) { this.qualifyingExam = qualifyingExam; }
    public String getDeclaredCategory() { return declaredCategory; }
    public void setDeclaredCategory(String declaredCategory) { this.declaredCategory = declaredCategory; }
    public String getEffectiveCategory() { return effectiveCategory; }
    public void setEffectiveCategory(String effectiveCategory) { this.effectiveCategory = effectiveCategory; }
    public String getDomicileState() { return domicileState; }
    public void setDomicileState(String domicileState) { this.domicileState = domicileState; }
    public BigDecimal getRawMarks() { return rawMarks; }
    public void setRawMarks(BigDecimal rawMarks) { this.rawMarks = rawMarks; }
    public BigDecimal getMarksScale() { return marksScale; }
    public void setMarksScale(BigDecimal marksScale) { this.marksScale = marksScale; }
    public BigDecimal getMarksPct() { return marksPct; }
    public void setMarksPct(BigDecimal marksPct) { this.marksPct = marksPct; }
    public Integer getMathsMarks() { return mathsMarks; }
    public void setMathsMarks(Integer mathsMarks) { this.mathsMarks = mathsMarks; }
    public Integer getItiDurationYears() { return itiDurationYears; }
    public void setItiDurationYears(Integer itiDurationYears) { this.itiDurationYears = itiDurationYears; }
    public String getEligibilityStatus() { return eligibilityStatus; }
    public void setEligibilityStatus(String eligibilityStatus) { this.eligibilityStatus = eligibilityStatus; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
    public String getHistoricalStatus() { return historicalStatus; }
    public void setHistoricalStatus(String historicalStatus) { this.historicalStatus = historicalStatus; }
    public LocalDateTime getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(LocalDateTime submittedAt) { this.submittedAt = submittedAt; }
}