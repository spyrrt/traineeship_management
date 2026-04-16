package myy803.traineeshipmanagement.services;

import java.util.Map;

import myy803.traineeshipmanagement.dto.EvaluationDto;

public interface EvaluationService {
    void submitCompanyEvaluation(int positionId, Map<String, Integer> companyStudentEvaluation);
    void submitProfessorEvaluation(int positionId, Map<String, Integer> professorStudentEvaluation,
                                Map<String, Integer> professorCompanyEvaluation);
    EvaluationDto getEvaluation(int positionId);
    void setFinalMark(int positionId, Boolean passed);
    boolean isEvaluationComplete(int positionId);
    boolean isFinalMarkSet(int positionId);
    boolean hasCompanyEvaluation(int positionId);
    boolean hasProfessorEvaluation(int positionId);
}	
