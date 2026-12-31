package com.admit_flow.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class ApplicationSubmitRequest {

    private String fullName;
    private LocalDate dateOfBirth;
    private String gender;
    private String mobile;
    private String route;
    private String qualifyingExam;
    private String declaredCategory;
    private String domicileState;
    private BigDecimal rawMarks;
    private BigDecimal marksScale;
    private Integer mathsMarks;
    private Integer itiDurationYears;
    private List<Long> preferenceCourseIds;

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }
    public String getRoute() { return route; }
    public void setRoute(String route) { this.route = route; }
    public String getQualifyingExam() { return qualifyingExam; }
    public void setQualifyingExam(String qualifyingExam) { this.qualifyingExam = qualifyingExam; }
    public String getDeclaredCategory() { return declaredCategory; }
    public void setDeclaredCategory(String declaredCategory) { this.declaredCategory = declaredCategory; }
    public String getDomicileState() { return domicileState; }
    public void setDomicileState(String domicileState) { this.domicileState = domicileState; }
    public BigDecimal getRawMarks() { return rawMarks; }
    public void setRawMarks(BigDecimal rawMarks) { this.rawMarks = rawMarks; }
    public BigDecimal getMarksScale() { return marksScale; }
    public void setMarksScale(BigDecimal marksScale) { this.marksScale = marksScale; }
    public Integer getMathsMarks() { return mathsMarks; }
    public void setMathsMarks(Integer mathsMarks) { this.mathsMarks = mathsMarks; }
    public Integer getItiDurationYears() { return itiDurationYears; }
    public void setItiDurationYears(Integer itiDurationYears) { this.itiDurationYears = itiDurationYears; }
    public List<Long> getPreferenceCourseIds() { return preferenceCourseIds; }
    public void setPreferenceCourseIds(List<Long> preferenceCourseIds) { this.preferenceCourseIds = preferenceCourseIds; }
}