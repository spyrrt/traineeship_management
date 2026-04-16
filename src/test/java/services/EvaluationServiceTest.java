package services;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import myy803.traineeshipmanagement.domainmodel.Evaluation;
import myy803.traineeshipmanagement.dto.EvaluationDto;
import myy803.traineeshipmanagement.mappers.EvaluationMapper;
import myy803.traineeshipmanagement.services.impl.EvaluationServiceImpl;

@SpringBootTest(classes = EvaluationServiceImpl.class)
public class EvaluationServiceTest {

    @Autowired
    private EvaluationServiceImpl evaluationService;

    @MockBean
    private EvaluationMapper evaluationMapper;

    @Test
    public void testSubmitCompanyEvaluation_NewEvaluationSaved() {
        int positionId = 1;
        Map<String, Integer> companyEval = new HashMap<>();
        companyEval.put("motivation", 4);
        companyEval.put("effectiveness", 3);
        companyEval.put("efficiency", 5);

        when(evaluationMapper.findByPositionId(positionId))
            .thenReturn(Optional.empty())
            .thenAnswer(invocation -> {
                Evaluation saved = new Evaluation();
                saved.setPositionId(positionId);
                saved.setCompanyStudentEvaluation(companyEval);
                return Optional.of(saved);
            });
        
        when(evaluationMapper.save(any(Evaluation.class))).thenAnswer(invocation -> invocation.getArgument(0));

        evaluationService.submitCompanyEvaluation(positionId, companyEval);

        verify(evaluationMapper, atLeastOnce()).save(argThat(evaluation ->
            evaluation.getPositionId() == positionId &&
            evaluation.getCompanyStudentEvaluation() != null
        ));
    }

    @Test
    public void testSubmitProfessorEvaluation_ExistingEvaluationUpdated() {
        int positionId = 2;
        Evaluation existing = new Evaluation();
        existing.setPositionId(positionId);

        Map<String, Integer> studentEval = new HashMap<>();
        studentEval.put("motivation", 5);
        Map<String, Integer> companyEval = new HashMap<>();
        companyEval.put("facilities", 4);

        when(evaluationMapper.findByPositionId(positionId)).thenReturn(Optional.of(existing));
        when(evaluationMapper.save(any(Evaluation.class))).thenAnswer(invocation -> invocation.getArgument(0));

        evaluationService.submitProfessorEvaluation(positionId, studentEval, companyEval);

        verify(evaluationMapper).save(argThat(evaluation ->
            evaluation.getProfessorStudentEvaluation() != null &&
            evaluation.getProfessorCompanyEvaluation() != null
        ));
    }

    @Test
    public void testGetEvaluation_ReturnsDtoWhenPresent() {
        int positionId = 3;
        Evaluation evaluation = new Evaluation();
        evaluation.setPositionId(positionId);
        evaluation.setPassed(true);
        
        Map<String, Integer> companyEval = new HashMap<>();
        companyEval.put("motivation", 3);
        evaluation.setCompanyStudentEvaluation(companyEval);
        
        Map<String, Integer> profStudentEval = new HashMap<>();
        profStudentEval.put("efficiency", 4);
        evaluation.setProfessorStudentEvaluation(profStudentEval);
        
        Map<String, Integer> profCompanyEval = new HashMap<>();
        profCompanyEval.put("guidance", 5);
        evaluation.setProfessorCompanyEvaluation(profCompanyEval);

        when(evaluationMapper.findByPositionId(positionId)).thenReturn(Optional.of(evaluation));

        EvaluationDto dto = evaluationService.getEvaluation(positionId);

        assertEquals(positionId, dto.getPositionId());
        assertEquals(true, dto.isPassed());
        assertEquals(3, dto.getCompanyStudentEvaluation().get("motivation"));
    }

    @Test
    public void testSetFinalMark_ThrowsIfEvaluationNotComplete() {
        int positionId = 4;
        Evaluation incomplete = new Evaluation();
        incomplete.setPositionId(positionId);
        incomplete.setCompanyStudentEvaluation(new HashMap<>()); 

        when(evaluationMapper.findByPositionId(positionId)).thenReturn(Optional.of(incomplete));

        RuntimeException ex = assertThrows(RuntimeException.class, () ->
            evaluationService.setFinalMark(positionId, true)
        );

        assertTrue(ex.getMessage().contains("not complete"));
    }

    @Test
    public void testIsEvaluationComplete_ReturnsTrueWhenAllEvaluationsExist() {
        int positionId = 5;
        Evaluation complete = new Evaluation();
        complete.setPositionId(positionId);
        
        Map<String, Integer> companyEval = new HashMap<>();
        companyEval.put("motivation", 4);
        companyEval.put("effectiveness", 3);
        companyEval.put("efficiency", 5);
        complete.setCompanyStudentEvaluation(companyEval);
        
        Map<String, Integer> profStudentEval = new HashMap<>();
        profStudentEval.put("motivation", 5);
        profStudentEval.put("effectiveness", 4);
        profStudentEval.put("efficiency", 3);
        complete.setProfessorStudentEvaluation(profStudentEval);
        
        Map<String, Integer> profCompanyEval = new HashMap<>();
        profCompanyEval.put("facilities", 5);
        profCompanyEval.put("guidance", 4);
        complete.setProfessorCompanyEvaluation(profCompanyEval);

        when(evaluationMapper.findByPositionId(positionId)).thenReturn(Optional.of(complete));

        assertTrue(evaluationService.isEvaluationComplete(positionId));
    }

    @Test
    public void testIsEvaluationComplete_ReturnsFalseWhenMissingEvaluations() {
        int positionId = 6;
        Evaluation incomplete = new Evaluation();
        incomplete.setPositionId(positionId);

        when(evaluationMapper.findByPositionId(positionId)).thenReturn(Optional.of(incomplete));

        assertFalse(evaluationService.isEvaluationComplete(positionId));
    }
}