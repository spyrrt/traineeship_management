package myy803.traineeshipmanagement.domainmodel;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PostLoad;
import jakarta.persistence.PostPersist;
import jakarta.persistence.PostUpdate;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import myy803.traineeshipmanagement.dto.EvaluationDto;

@Entity
@Table(name="position_evaluations")
public class Evaluation {

    @Id
    @Column(name="position_id")
    private int positionId;

    @Transient
    private Map<String, Integer> companyStudentEvaluation;
    
    @Transient
    private Map<String, Integer> professorStudentEvaluation;
    
    @Transient
    private Map<String, Integer> professorCompanyEvaluation;

    @Column(name="company_student_motivation")
    private Integer companyStudentMotivation;
    
    @Column(name="company_student_effectiveness")
    private Integer companyStudentEffectiveness;
    
    @Column(name="company_student_efficiency")
    private Integer companyStudentEfficiency;
    
    @Column(name="professor_student_motivation")
    private Integer professorStudentMotivation;
    
    @Column(name="professor_student_effectiveness")
    private Integer professorStudentEffectiveness;
    
    @Column(name="professor_student_efficiency")
    private Integer professorStudentEfficiency;
    
    @Column(name="professor_company_facilities")
    private Integer professorCompanyFacilities;
    
    @Column(name="professor_company_guidance")
    private Integer professorCompanyGuidance;

    @Column(name="passed")
    private Boolean passed;

    public Evaluation() {
        companyStudentEvaluation = new HashMap<>();
        professorStudentEvaluation = new HashMap<>();
        professorCompanyEvaluation = new HashMap<>();
        initializeMaps();
    }

    @PostLoad
    @PostPersist
    @PostUpdate
    private void initializeMaps() {
        companyStudentEvaluation.clear();
        if (companyStudentMotivation != null) 
            companyStudentEvaluation.put("motivation", companyStudentMotivation);
        if (companyStudentEffectiveness != null) 
            companyStudentEvaluation.put("effectiveness", companyStudentEffectiveness);
        if (companyStudentEfficiency != null) 
            companyStudentEvaluation.put("efficiency", companyStudentEfficiency);

        professorStudentEvaluation.clear();
        if (professorStudentMotivation != null) 
            professorStudentEvaluation.put("motivation", professorStudentMotivation);
        if (professorStudentEffectiveness != null) 
            professorStudentEvaluation.put("effectiveness", professorStudentEffectiveness);
        if (professorStudentEfficiency != null) 
            professorStudentEvaluation.put("efficiency", professorStudentEfficiency);

        professorCompanyEvaluation.clear();
        if (professorCompanyFacilities != null) 
            professorCompanyEvaluation.put("facilities", professorCompanyFacilities);
        if (professorCompanyGuidance != null) 
            professorCompanyEvaluation.put("guidance", professorCompanyGuidance);
    }

    @PrePersist
    @PreUpdate
    private void updateDatabaseFields() {
        companyStudentMotivation = companyStudentEvaluation.get("motivation");
        companyStudentEffectiveness = companyStudentEvaluation.get("effectiveness");
        companyStudentEfficiency = companyStudentEvaluation.get("efficiency");

        professorStudentMotivation = professorStudentEvaluation.get("motivation");
        professorStudentEffectiveness = professorStudentEvaluation.get("effectiveness");
        professorStudentEfficiency = professorStudentEvaluation.get("efficiency");

        professorCompanyFacilities = professorCompanyEvaluation.get("facilities");
        professorCompanyGuidance = professorCompanyEvaluation.get("guidance");
    }

    public EvaluationDto buildEvaluationDto() {
        EvaluationDto evaluationDto = new EvaluationDto(positionId, 
                new HashMap<>(this.companyStudentEvaluation), new HashMap<>(this.professorStudentEvaluation), 
                new HashMap<>(this.professorCompanyEvaluation), passed);
        return evaluationDto;
    }

    public Map<String, Integer> getCompanyStudentEvaluation() {
        return companyStudentEvaluation;
    }

    public void setCompanyStudentEvaluation(Map<String, Integer> companyStudentEvaluation) {
        this.companyStudentEvaluation = Objects.requireNonNullElseGet(companyStudentEvaluation, HashMap::new);
        this.companyStudentEvaluation.putIfAbsent("motivation", null);
        this.companyStudentEvaluation.putIfAbsent("effectiveness", null);
        this.companyStudentEvaluation.putIfAbsent("efficiency", null);
        updateDatabaseFields();
    }

    public Map<String, Integer> getProfessorStudentEvaluation() {
        return professorStudentEvaluation;
    }

    public void setProfessorStudentEvaluation(Map<String, Integer> professorStudentEvaluation) {
        this.professorStudentEvaluation = Objects.requireNonNullElseGet(professorStudentEvaluation, HashMap::new);
        this.professorStudentEvaluation.putIfAbsent("motivation", null);
        this.professorStudentEvaluation.putIfAbsent("effectiveness", null);
        this.professorStudentEvaluation.putIfAbsent("efficiency", null);
        updateDatabaseFields();
    }

    public Map<String, Integer> getProfessorCompanyEvaluation() {
        return professorCompanyEvaluation;
    }

    public void setProfessorCompanyEvaluation(Map<String, Integer> professorCompanyEvaluation) {
        this.professorCompanyEvaluation = Objects.requireNonNullElseGet(professorCompanyEvaluation, HashMap::new);
        this.professorCompanyEvaluation.putIfAbsent("facilities", null);
        this.professorCompanyEvaluation.putIfAbsent("guidance", null);
        updateDatabaseFields();
    }

    public int getPositionId() {
        return positionId;
    }

    public void setPositionId(int positionId) {
        this.positionId = positionId;
    }

    public Boolean isPassed() {
        return passed;
    }

    public void setPassed(Boolean passed) {
        this.passed = passed;
    }
}