package myy803.traineeshipmanagement.domainmodel.searchstrategies;

import java.util.List;

import org.springframework.stereotype.Component;

import myy803.traineeshipmanagement.domainmodel.Interest;
import myy803.traineeshipmanagement.domainmodel.Position;
import myy803.traineeshipmanagement.domainmodel.Professor;
import myy803.traineeshipmanagement.dto.SearchDto;
import myy803.traineeshipmanagement.mappers.PositionMapper;
import myy803.traineeshipmanagement.mappers.ProfessorMapper;

@Component
public class ExactSearchStrategy extends AbstractSearchStrategy{
	
    
    public ExactSearchStrategy(PositionMapper positionMapper, ProfessorMapper professorMapper) {
        super(positionMapper, professorMapper);
    }

    @Override
    protected boolean checkIfInterestsMatch(SearchDto searchDto, Position position) {
        List<Integer> studentInterestIds = searchDto.getStudentInterestIds();
        
        if (studentInterestIds == null || studentInterestIds.isEmpty()) 
            return false;
        
        if (position.getPositionInterests() == null || position.getPositionInterests().isEmpty())
            return false;
        
        for (Interest positionInterest : position.getPositionInterests()) 
            if (!studentInterestIds.contains(positionInterest.getInterestId())) 
                return false; 
        
        return true; 
    }

    @Override
    protected boolean checkIfInterestsMatch(SearchDto searchDto, Professor professor) {
        List<Integer> positionInterestIds = searchDto.getPositionInterestIds();

        if (positionInterestIds == null || positionInterestIds.isEmpty())
            return false;

        if (professor.getProfessorInterests() == null || professor.getProfessorInterests().isEmpty())
            return false;

        for (Interest professorInterest : professor.getProfessorInterests())
            if (!positionInterestIds.contains(professorInterest.getInterestId()))
                return false;

        return true;
    }
}
