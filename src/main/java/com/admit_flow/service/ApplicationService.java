package com.admit_flow.service;

import com.admit_flow.dto.ApplicationSubmitRequest;
import com.admit_flow.entity.*;
import com.admit_flow.exception.BadRequestException;
import com.admit_flow.exception.NotFoundException;
import com.admit_flow.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class ApplicationService {

    private final InstitutionRepository institutionRepository;
    private final ApplicantRepository applicantRepository;
    private final ApplicationRepository applicationRepository;
    private final CourseRepository courseRepository;
    private final ApplicationPreferenceRepository preferenceRepository;

    public ApplicationService(InstitutionRepository institutionRepository,
                              ApplicantRepository applicantRepository,
                              ApplicationRepository applicationRepository,
                              CourseRepository courseRepository,
                              ApplicationPreferenceRepository preferenceRepository) {
        this.institutionRepository = institutionRepository;
        this.applicantRepository = applicantRepository;
        this.applicationRepository = applicationRepository;
        this.courseRepository = courseRepository;
        this.preferenceRepository = preferenceRepository;
    }

    @Transactional
    public Application submit(ApplicationSubmitRequest req) {
        validate(req);

        Institution institution = institutionRepository.findById(1L)
                .orElseThrow(() -> new NotFoundException("Institution not found"));

        Applicant applicant = new Applicant();
        applicant.setInstitution(institution);
        applicant.setFullName(req.getFullName().trim());
        applicant.setDateOfBirth(req.getDateOfBirth());
        applicant.setGender(req.getGender());
        applicant.setMobile(req.getMobile());
        applicant = applicantRepository.save(applicant);

        int year = 2026;
        long next = applicationRepository.countByAcademicYear(year) + 1;
        String applicationNo = "DTE" + year + String.format("%06d", next);

        Application app = new Application();
        app.setInstitution(institution);
        app.setApplicant(applicant);
        app.setAcademicYear(year);
        app.setApplicationNo(applicationNo);
        app.setRoute(req.getRoute());
        app.setQualifyingExam(req.getQualifyingExam());
        app.setDeclaredCategory(req.getDeclaredCategory());
        app.setDomicileState(req.getDomicileState());

        String domicile = req.getDomicileState();
        if ("MH".equalsIgnoreCase(domicile)
                || "MAHARASHTRA".equalsIgnoreCase(domicile)) {
            app.setEffectiveCategory(req.getDeclaredCategory());
        } else {
            app.setEffectiveCategory("GENERAL");
        }

        app.setRawMarks(req.getRawMarks());
        app.setMarksScale(req.getMarksScale());
        BigDecimal pct = req.getRawMarks()
                .multiply(new BigDecimal("100"))
                .divide(req.getMarksScale(), 2, RoundingMode.HALF_UP);
        app.setMarksPct(pct);

        app.setMathsMarks(req.getMathsMarks());
        app.setItiDurationYears(req.getItiDurationYears());
        app.setEligibilityStatus("PENDING");
        app.setStatus("SUBMITTED");
        app.setSource("ONLINE");
        app.setSubmittedAt(LocalDateTime.now());
        app = applicationRepository.save(app);

        List<Long> prefs = req.getPreferenceCourseIds();
        for (int i = 0; i < prefs.size(); i++) {
            Long courseId = prefs.get(i);
            Course course = courseRepository.findById(courseId)
                    .orElseThrow(() -> new NotFoundException("Course not found: " + courseId));
            ApplicationPreference pref = new ApplicationPreference();
            pref.setId(new ApplicationPreferenceId(app.getId(), i + 1));
            pref.setApplication(app);
            pref.setCourse(course);
            preferenceRepository.save(pref);
        }

        return app;
    }

    private void validate(ApplicationSubmitRequest req) {
        if (req == null) {
            throw new BadRequestException("Request body is required");
        }
        if (!"FY".equals(req.getRoute()) && !"DSY".equals(req.getRoute())) {
            throw new BadRequestException("Route must be FY or DSY");
        }
        if (req.getFullName() == null || req.getFullName().isBlank()) {
            throw new BadRequestException("Full name is required");
        }
        if (req.getDateOfBirth() == null) {
            throw new BadRequestException("Date of birth is required");
        }
        if (req.getDateOfBirth().isAfter(LocalDate.now())) {
            throw new BadRequestException("Date of birth cannot be in future");
        }
        if (req.getMobile() == null || !req.getMobile().matches("[6-9][0-9]{9}")) {
            throw new BadRequestException("Mobile must be a valid 10 digit number");
        }
        if (req.getRoute() == null || req.getRoute().isBlank()) {
            throw new BadRequestException("Route is required");
        }
        if (req.getDeclaredCategory() == null || req.getDeclaredCategory().isBlank()) {
            throw new BadRequestException("Category is required");
        }
        if (req.getDomicileState() == null || req.getDomicileState().isBlank()) {
            throw new BadRequestException("Domicile state is required");
        }
        if (req.getRawMarks() == null || req.getMarksScale() == null) {
            throw new BadRequestException("Marks are required");
        }
        if (req.getMarksScale().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BadRequestException("Marks scale must be greater than zero");
        }
        if (req.getRawMarks().compareTo(BigDecimal.ZERO) < 0
                || req.getRawMarks().compareTo(req.getMarksScale()) > 0) {
            throw new BadRequestException("Raw marks must be between 0 and marks scale");
        }
        if (req.getPreferenceCourseIds() == null || req.getPreferenceCourseIds().isEmpty()) {
            throw new BadRequestException("At least one course preference is required");
        }
        Set<Long> unique = new HashSet<>(req.getPreferenceCourseIds());
        if (unique.size() != req.getPreferenceCourseIds().size()) {
            throw new BadRequestException("Duplicate course preference is not allowed");
        }
    }
}