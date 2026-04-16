package myy803.traineeshipmanagement.services.impl;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import myy803.traineeshipmanagement.domainmodel.Evaluation;
import myy803.traineeshipmanagement.dto.EvaluationDto;
import myy803.traineeshipmanagement.mappers.EvaluationMapper;
import myy803.traineeshipmanagement.services.EvaluationService;

@Service
public class EvaluationServiceImpl implements EvaluationService {

    @Autowired
    private EvaluationMapper evaluationMapper;

    @Transactional
    @Override
    public void submitCompanyEvaluation(int positionId, 
                                    Map<String, Integer> companyStudentEvaluation) {
        Evaluation evaluation = evaluationMapper.findByPositionId(positionId)
            .orElseGet(() -> {
                Evaluation newEval = new Evaluation();
                newEval.setPositionId(positionId);
                newEval.setCompanyStudentEvaluation(new HashMap<>());
                newEval.setProfessorStudentEvaluation(new HashMap<>());
                newEval.setProfessorCompanyEvaluation(new HashMap<>());
                return evaluationMapper.save(newEval);
            });
        
        evaluation.setCompanyStudentEvaluation(companyStudentEvaluation);
        evaluationMapper.save(evaluation);
    }

    @Transactional
    @Override
    public void submitProfessorEvaluation(int positionId, 
                                    Map<String, Integer> professorStudentEvaluation,
                                    Map<String, Integer> professorCompanyEvaluation) {
        Evaluation evaluation = evaluationMapper.findByPositionId(positionId)
            .orElseGet(() -> {
                Evaluation newEval = new Evaluation();
                newEval.setPositionId(positionId);
                newEval.setCompanyStudentEvaluation(new HashMap<>());
                newEval.setProfessorStudentEvaluation(new HashMap<>());
                newEval.setProfessorCompanyEvaluation(new HashMap<>());
                return evaluationMapper.save(newEval); 
            });
        
        evaluation.setProfessorStudentEvaluation(professorStudentEvaluation);
        evaluation.setProfessorCompanyEvaluation(professorCompanyEvaluation);
        evaluationMapper.save(evaluation);
    }

    @Override
    public EvaluationDto getEvaluation(int positionId) {
        return evaluationMapper.findByPositionId(positionId)
            .map(evaluation -> {
                EvaluationDto dto = new EvaluationDto();
                dto.setPositionId(positionId);
                dto.setCompanyStudentEvaluation(evaluation.getCompanyStudentEvaluation());
                dto.setProfessorStudentEvaluation(evaluation.getProfessorStudentEvaluation());
                dto.setProfessorCompanyEvaluation(evaluation.getProfessorCompanyEvaluation());
                dto.setPassed(evaluation.isPassed());
                return dto;
            })
            .orElseGet(() -> {
                EvaluationDto dto = new EvaluationDto(); 
                dto.setPositionId(positionId);
                return dto;
            });
    }

    @Override
    public void setFinalMark(int positionId, Boolean passed) {
        Evaluation evaluation = evaluationMapper.findByPositionId(positionId)
            .orElseThrow(() -> new RuntimeException("Evaluation not found"));
        
        if (!isEvaluationComplete(positionId)) {
            throw new RuntimeException("Evaluations not complete");
        }
        
        evaluation.setPassed(passed); 
        evaluationMapper.save(evaluation);
    }

    @Override
    public boolean isEvaluationComplete(int positionId) {
        return evaluationMapper.findByPositionId(positionId)
            .map(eval -> {
                Map<String, Integer> companyEval = eval.getCompanyStudentEvaluation();
                Map<String, Integer> profStudentEval = eval.getProfessorStudentEvaluation();
                Map<String, Integer> profCompanyEval = eval.getProfessorCompanyEvaluation();
                
                return companyEval != null && containsAllKeys(companyEval, "motivation", "effectiveness", "efficiency") &&
                       profStudentEval != null && containsAllKeys(profStudentEval, "motivation", "effectiveness", "efficiency") &&
                       profCompanyEval != null && containsAllKeys(profCompanyEval, "facilities", "guidance");
            })
            .orElse(false);
    }

    private boolean containsAllKeys(Map<String, Integer> map, String... keys) {
        if (map == null) return false;
        for (String key : keys) {
            if (!map.containsKey(key) || map.get(key) == null) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean isFinalMarkSet(int positionId) {
        return evaluationMapper.findByPositionId(positionId)
            .map(evaluation -> evaluation.isPassed() != null)
            .orElse(false);
    }

    @Override
    public boolean hasCompanyEvaluation(int positionId) {
        return evaluationMapper.findByPositionId(positionId)
                .map(eval -> eval.getCompanyStudentEvaluation() != null 
                    && !eval.getCompanyStudentEvaluation().isEmpty()
                    && eval.getCompanyStudentEvaluation().values().stream().allMatch(v -> v != null))
                .orElse(false);
    }

    @Override
    public boolean hasProfessorEvaluation(int positionId) {
        return evaluationMapper.findByPositionId(positionId)
                .map(eval -> eval.getProfessorStudentEvaluation() != null 
                    && !eval.getProfessorStudentEvaluation().isEmpty()
                    && eval.getProfessorStudentEvaluation().values().stream().allMatch(v -> v != null)
                    && eval.getProfessorCompanyEvaluation() != null
                    && !eval.getProfessorCompanyEvaluation().isEmpty()
                    && eval.getProfessorCompanyEvaluation().values().stream().allMatch(v -> v != null))
                .orElse(false);
    }
}