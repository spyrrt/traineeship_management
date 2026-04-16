package myy803.traineeshipmanagement.domainmodel.searchstrategies;

import java.util.List;

import myy803.traineeshipmanagement.dto.PositionDto;
import myy803.traineeshipmanagement.dto.ProfessorDto;
import myy803.traineeshipmanagement.dto.SearchDto;

public interface SearchStrategy {
    List<PositionDto> searchPositions(SearchDto searchDto);
    List<ProfessorDto> searchProfessors(SearchDto searchDto);
}
