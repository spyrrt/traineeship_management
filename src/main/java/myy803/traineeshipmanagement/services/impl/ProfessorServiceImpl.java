package myy803.traineeshipmanagement.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import myy803.traineeshipmanagement.domainmodel.Professor;
import myy803.traineeshipmanagement.dto.ProfessorDto;
import myy803.traineeshipmanagement.mappers.ProfessorMapper;
import myy803.traineeshipmanagement.services.ProfessorService;
import myy803.traineeshipmanagement.services.ProfileService;

@Service
public class ProfessorServiceImpl extends ProfileService<Professor, ProfessorDto> implements ProfessorService {
	
	@Autowired
	private ProfessorMapper professorMapper;

    @Override
    protected Professor createNewEntity(Class<Professor> entityClass) {
        return new Professor();
    }

    @Override
    protected void buildProfile(ProfessorDto professorDto, Professor professor) {
        professorDto.buildProfessorProfile(professor);
    }

    @Override
    protected ProfessorDto createNewDto(Class<ProfessorDto> dtoClass) {
        return new ProfessorDto();
    }

    @Override
    protected ProfessorDto buildDto(Professor professor) {
        return professor.buildProfessorDto();
    }

    @Override
    public void saveProfessorProfile(ProfessorDto professorDto) {
        saveProfile(professorDto, Professor.class);
    }

    @Override
    public ProfessorDto retrieveProfessorProfile(String username) {
        return retrieveProfile(username, ProfessorDto.class);
    }
    
    @Override
    public List<ProfessorDto> getAllProfessors() {
        return professorMapper.findAll().stream()
                .map(professor -> {
                    ProfessorDto professorDto = new ProfessorDto(professor.getUsername(), professor.getFullName());
                    professorDto.setProfessorInterests(professor.getProfessorInterests());
                    return professorDto;
                })
                .collect(Collectors.toList());
    }
}