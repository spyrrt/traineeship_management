package myy803.traineeshipmanagement.services;

import java.util.List;

import myy803.traineeshipmanagement.dto.PositionDto;
import myy803.traineeshipmanagement.dto.ProfessorDto;
import myy803.traineeshipmanagement.dto.SearchDto;

public interface SearchService {
    public List<PositionDto> searchPositions(SearchDto searchDto);
    public List<ProfessorDto> searchProfessors(SearchDto searchDto);
}
