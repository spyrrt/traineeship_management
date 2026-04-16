package myy803.traineeshipmanagement.services;

import java.util.List;

import myy803.traineeshipmanagement.dto.PositionDto;

public interface PositionService {
    List<PositionDto> listPositions(String companyUsername);
    List<PositionDto> listAssignedPositions(String companyUsername);
    List<PositionDto> listSupervisedPositions(String professorUsername);
    List<PositionDto> listInProgressPositions();
    List<PositionDto> listAllAvailablePositions();


    void savePosition(String companyUsername, PositionDto positionDto);
    void deletePosition(int positionId);

    void assignPositionToStudent(String username, int positionId);
    void assignProfessorToPosition(String username, int positionId);
    
    PositionDto getPositionById(int positionId);
    PositionDto getAssignedPosition(String studentUsername);
    boolean isStudentAssignedToPosition(String studentUsername);

}
