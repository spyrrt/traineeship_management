package myy803.traineeshipmanagement.dto;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import myy803.traineeshipmanagement.domainmodel.Evaluation;

public class EvaluationDto {
    private int positionId;
    private Map<String, Integer> companyStudentEvaluation;
    private Map<String, Integer> professorStudentEvaluation;
    private Map<String, Integer> professorCompanyEvaluation;
    private Boolean passed;

    public EvaluationDto() {
        this.companyStudentEvaluation = new HashMap<>();
        this.professorStudentEvaluation = new HashMap<>();
        this.professorCompanyEvaluation = new HashMap<>();
        initializeMaps();
    }

    public EvaluationDto(int positionId, 
                    Map<String, Integer> companyStudentEvaluation, 
                    Map<String, Integer> professorStudentEvaluation, 
                    Map<String, Integer> professorCompanyEvaluation, 
                    Boolean passed) {
        this();
        this.positionId = positionId;
        this.companyStudentEvaluation.putAll(Objects.requireNonNullElse(companyStudentEvaluation, new HashMap<>()));
        this.professorStudentEvaluation.putAll(Objects.requireNonNullElse(professorStudentEvaluation, new HashMap<>()));
        this.professorCompanyEvaluation.putAll(Objects.requireNonNullElse(professorCompanyEvaluation, new HashMap<>()));
        this.passed = passed;
        ensureAllKeysPresent();
    }

    private void initializeMaps() {
        companyStudentEvaluation.putIfAbsent("motivation", null);
        companyStudentEvaluation.putIfAbsent("effectiveness", null);
        companyStudentEvaluation.putIfAbsent("efficiency", null);

        professorStudentEvaluation.putIfAbsent("motivation", null);
        professorStudentEvaluation.putIfAbsent("effectiveness", null);
        professorStudentEvaluation.putIfAbsent("efficiency", null);

        professorCompanyEvaluation.putIfAbsent("facilities", null);
        professorCompanyEvaluation.putIfAbsent("guidance", null);
    }

    private void ensureAllKeysPresent() {
        initializeMaps();
    }

    public Evaluation buildEvaluation() {
        Evaluation evaluation = new Evaluation();
        evaluation.setPositionId(this.positionId);
        evaluation.setCompanyStudentEvaluation(new HashMap<>(this.companyStudentEvaluation));
        evaluation.setProfessorStudentEvaluation(new HashMap<>(this.professorStudentEvaluation));
        evaluation.setProfessorCompanyEvaluation(new HashMap<>(this.professorCompanyEvaluation));
        evaluation.setPassed(passed);
        return evaluation; 
    }

    public int getPositionId() {
        return positionId;
    }

    public void setPositionId(int positionId) {
        this.positionId = positionId;
    }

    public Map<String, Integer> getCompanyStudentEvaluation() {
        return new HashMap<>(companyStudentEvaluation);
    }

    public void setCompanyStudentEvaluation(Map<String, Integer> companyStudentEvaluation) {
        this.companyStudentEvaluation = Objects.requireNonNullElseGet(companyStudentEvaluation, HashMap::new);
        ensureAllKeysPresent();
    }

    public Map<String, Integer> getProfessorStudentEvaluation() {
        return new HashMap<>(professorStudentEvaluation);
    }

    public void setProfessorStudentEvaluation(Map<String, Integer> professorStudentEvaluation) {
        this.professorStudentEvaluation = Objects.requireNonNullElseGet(professorStudentEvaluation, HashMap::new);
        ensureAllKeysPresent();
    }

    public Map<String, Integer> getProfessorCompanyEvaluation() {
        return new HashMap<>(professorCompanyEvaluation);
    }

    public void setProfessorCompanyEvaluation(Map<String, Integer> professorCompanyEvaluation) {
        this.professorCompanyEvaluation = Objects.requireNonNullElseGet(professorCompanyEvaluation, HashMap::new);
        ensureAllKeysPresent();
    }

    public Boolean isPassed() {
        return passed;
    }

    public void setPassed(Boolean passed) {
        this.passed = passed;
    }
}