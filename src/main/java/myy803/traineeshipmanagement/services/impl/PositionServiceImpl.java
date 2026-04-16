package myy803.traineeshipmanagement.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import myy803.traineeshipmanagement.domainmodel.Company;
import myy803.traineeshipmanagement.domainmodel.Position;
import myy803.traineeshipmanagement.domainmodel.Professor;
import myy803.traineeshipmanagement.domainmodel.Student;
import myy803.traineeshipmanagement.dto.PositionDto;
import myy803.traineeshipmanagement.mappers.CompanyMapper;
import myy803.traineeshipmanagement.mappers.PositionMapper;
import myy803.traineeshipmanagement.mappers.ProfessorMapper;
import myy803.traineeshipmanagement.mappers.StudentMapper;
import myy803.traineeshipmanagement.services.PositionService;

@Service
public class PositionServiceImpl implements PositionService{

    @Autowired
    private CompanyMapper companyMapper;

    @Autowired
    private PositionMapper positionMapper;

    @Autowired
    private StudentMapper studentMapper;

    @Autowired
    private ProfessorMapper professorMapper;

    @Override
    public List<PositionDto> listPositions(String companyUsername) {
        Optional<Company> optCompany = companyMapper.findByUsername(companyUsername);
        Company company = optCompany.orElseThrow(() -> new RuntimeException("Company not found"));
        return company.buildPositionDtos();
    }

    @Override
    public List<PositionDto> listAssignedPositions(String companyUsername) {
        companyMapper.findByUsername(companyUsername)
        .orElseThrow(() -> new RuntimeException("Company not found"));

        List<Position> assignedPositions = positionMapper.findByCompanyUsernameAndTraineeUsernameIsNotNull(companyUsername);
        List<PositionDto> assignedPositionDtos = new ArrayList<>();
        for (Position position : assignedPositions) 
            assignedPositionDtos.add(position.builPositionDto());
        
        return assignedPositionDtos;
    }

    @Override
    public List<PositionDto> listSupervisedPositions(String professorUsername) {
        professorMapper.findByUsername(professorUsername)
        .orElseThrow(() -> new RuntimeException("Professor not found"));

        List<Position> supervisedPositions = positionMapper.findBySupervisorUsername(professorUsername);
        List<PositionDto> supervisedPositionDtos = new ArrayList<>();
        for (Position position : supervisedPositions)
            supervisedPositionDtos.add(position.builPositionDto());
        
        return supervisedPositionDtos;
    }

    @Override
    public List<PositionDto> listInProgressPositions() {
        List<Position> inProgressPositions = positionMapper.findByCompanyUsernameIsNotNullAndTraineeUsernameIsNotNullAndSupervisorUsernameIsNotNull();
        List<PositionDto> inProgressPositionDtos = new ArrayList<>();
        for (Position position : inProgressPositions)
            inProgressPositionDtos.add(position.builPositionDto());

        return inProgressPositionDtos;
    }
    
    @Override
    public List<PositionDto> listAllAvailablePositions() {
        List<Position> availablePositions = positionMapper.findByTraineeUsernameIsNull();
        List<PositionDto> dtos = new ArrayList<>();
        for (Position p : availablePositions) {
            dtos.add(p.builPositionDto());
        }
        return dtos;
    }

    @Override
    public void savePosition(String companyUsername, PositionDto positionDto) {
        Optional<Company> optCompany = companyMapper.findByUsername(companyUsername);
        Company company = optCompany.orElseThrow(() -> new RuntimeException("Company not found"));
        
        Position position = positionDto.buildPosition();
        company.addPosition(position);
        
        companyMapper.save(company);
    }

    @Override
    public void deletePosition(int positionId) {
        Optional<Position> optPosition = positionMapper.findById(positionId);
        Position position = optPosition.orElseThrow(() -> new RuntimeException("Position not found"));

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String companyUsername = authentication.getName();

        Optional<Company> optCompany = companyMapper.findByUsername(companyUsername);
        Company company = optCompany.orElseThrow(() -> new RuntimeException("Company not found"));
        
        company.removePosition(position);
        companyMapper.save(company);
        positionMapper.delete(position);
    }

    @Override
    public void assignPositionToStudent(String username, int positionId) {
        Optional<Position> optPosition = positionMapper.findById(positionId);
        Position position = optPosition.orElseThrow(() -> new RuntimeException("Position not found"));
        Optional<Student> optStudent = studentMapper.findByUsername(username);
        Student student = optStudent.orElseThrow(() -> new RuntimeException("Student not found"));

        position.setTraineeUsername(username);
        positionMapper.save(position);
        student.setLookingForTraining(false);
        studentMapper.save(student);
    }

    @Override
    public void assignProfessorToPosition(String username, int positionId) {
        Optional<Position> optPosition = positionMapper.findById(positionId);
        Position position = optPosition.orElseThrow(() -> new RuntimeException("Position not found"));
        Optional<Professor> optProfessor = professorMapper.findByUsername(username);
        Professor professor = optProfessor.orElseThrow(() -> new RuntimeException("Professor not found"));

        position.setSupervisorUsername(username);
        positionMapper.save(position);
        professor.assign(position);
        professorMapper.save(professor);
    }
    
    @Override
    public PositionDto getPositionById(int positionId) {
        Optional<Position> optPosition = positionMapper.findById(positionId);
        Position position = optPosition.orElseThrow(() -> new RuntimeException("Position not found"));

        return position.builPositionDto();
    }
    
    @Override
    public PositionDto getAssignedPosition(String studentUsername) {
        Position position = positionMapper.findByTraineeUsername(studentUsername)
            .orElse(null);

        if (position == null) {
            return null;
        }

        return position.builPositionDto();
    }

    @Override
    public boolean isStudentAssignedToPosition(String studentUsername) {
        return positionMapper.findByTraineeUsername(studentUsername).isPresent();
    }

}
