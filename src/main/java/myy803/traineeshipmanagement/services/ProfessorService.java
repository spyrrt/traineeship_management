package myy803.traineeshipmanagement.services;

import java.util.List;

import myy803.traineeshipmanagement.dto.ProfessorDto;

public interface ProfessorService {
    public void saveProfessorProfile(ProfessorDto professortDto);
    public ProfessorDto retrieveProfessorProfile(String username);
    public List<ProfessorDto> getAllProfessors();
}