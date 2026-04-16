package myy803.traineeshipmanagement.domainmodel.searchstrategies;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import myy803.traineeshipmanagement.domainmodel.Position;
import myy803.traineeshipmanagement.domainmodel.Professor;
import myy803.traineeshipmanagement.domainmodel.Skill;
import myy803.traineeshipmanagement.dto.PositionDto;
import myy803.traineeshipmanagement.dto.ProfessorDto;
import myy803.traineeshipmanagement.dto.SearchDto;
import myy803.traineeshipmanagement.mappers.PositionMapper;
import myy803.traineeshipmanagement.mappers.ProfessorMapper;

public abstract class AbstractSearchStrategy implements SearchStrategy{

    @Autowired
    PositionMapper positionMapper;

    @Autowired
    ProfessorMapper professorMapper;

    public AbstractSearchStrategy() {}

    public AbstractSearchStrategy(PositionMapper positionMapper) {
        this.positionMapper = positionMapper;
    }

    public AbstractSearchStrategy(ProfessorMapper professorMapper) {
        this.professorMapper = professorMapper;
    }
    
    public AbstractSearchStrategy(PositionMapper positionMapper , ProfessorMapper professorMapper) {
    	this.positionMapper = positionMapper;
    }
    @Override
    public List<PositionDto> searchPositions(SearchDto searchDto) {
        List<PositionDto> positionDtos = new ArrayList<>();
        List<Position> positions = makeInitialListOfPositions(searchDto);

        for (Position position : positions) {
            if (position.getTraineeUsername() != null) continue;

            boolean doInterestsMatch = true;
            boolean doesLocationMatch = true;

            if (!searchDto.getStudentInterestIds().isEmpty()) 
                doInterestsMatch = checkIfInterestsMatch(searchDto, position);

            if (searchDto.getPreferredLocation() != null) 
                doesLocationMatch = checkIfLocationMatches(searchDto, position);

            if (doInterestsMatch && doesLocationMatch) 
                positionDtos.add(position.builPositionDto());
        }

        return positionDtos;
    }


    private List<Position> makeInitialListOfPositions(SearchDto searchDto) {
        List<Integer> studentSkillIds = searchDto.getStudentSkillIds();
        if (studentSkillIds == null || studentSkillIds.isEmpty()) {
        	 return positionMapper.findAll();
        }
    
        List<Position> positionsWithSharedSkills = positionMapper.findByPositionSkills_SkillIdIn(studentSkillIds);
        List<Position> matchingPositions = new ArrayList<>();
    
        for (Position position : positionsWithSharedSkills) {
            if (position.getTraineeUsername() != null) continue;
    
            boolean hasAllSkills = true;
            for (Skill skill : position.getPositionSkills()) 
                if (!studentSkillIds.contains(skill.getSkillId())) {
                    hasAllSkills = false;
                    break;
                }
            
            if (hasAllSkills) matchingPositions.add(position);
        }
    
        return matchingPositions;
    }

    private boolean checkIfLocationMatches(SearchDto searchDto, Position position) {
        return position.getLocation().equals(searchDto.getPreferredLocation());
    }
    
    protected abstract boolean checkIfInterestsMatch(SearchDto searchDto, Position position);


    @Override
    public List<ProfessorDto> searchProfessors(SearchDto searchDto) {
        List<ProfessorDto> professorDtos = new ArrayList<>();

        List<Professor> professors = professorMapper.findAll();

        if(!searchDto.getPositionInterestIds().isEmpty()) {
            for(Professor professor : professors) 
                if (checkIfInterestsMatch(searchDto, professor))
                    professorDtos.add(professor.buildProfessorDto());
                    return professorDtos;
        }else
            professorDtos = getProfessorsWithMinWorkload(professors);

        return professorDtos;
    }

    protected abstract boolean checkIfInterestsMatch(SearchDto searchDto, Professor professor);

    public List<ProfessorDto> getProfessorsWithMinWorkload(List<Professor> professors) {
        List<ProfessorDto> professorDtos = new ArrayList<>();

        int minWorkload = Integer.MAX_VALUE;
        for (Professor professor : professors) {
            int currentLoad = professor.getCurrentLoad();
            if (currentLoad < minWorkload) {
                minWorkload = currentLoad;
            }
        }

        for (Professor professor : professors) 
            if (professor.getCurrentLoad() == minWorkload) 
                professorDtos.add(professor.buildProfessorDto());
        
        return professorDtos;
    }
}
