package myy803.traineeshipmanagement.domainmodel.searchstrategies;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Component;

import myy803.traineeshipmanagement.domainmodel.Interest;
import myy803.traineeshipmanagement.domainmodel.Position;
import myy803.traineeshipmanagement.domainmodel.Professor;
import myy803.traineeshipmanagement.dto.SearchDto;
import myy803.traineeshipmanagement.mappers.PositionMapper;
import myy803.traineeshipmanagement.mappers.ProfessorMapper;

@Component
public class ApproximateSearchStrategy extends AbstractSearchStrategy{

    private static final double SIMILARITY_THRESHOLD = 0.3;

    public ApproximateSearchStrategy(PositionMapper positionMapper , ProfessorMapper professorMapper) {
        super(positionMapper , professorMapper);
    }

    @Override
    protected boolean checkIfInterestsMatch(SearchDto searchDto, Position position) {
        List<Integer> studentInterestIds = searchDto.getStudentInterestIds();
        
        if (studentInterestIds == null || studentInterestIds.isEmpty()) 
            return false;
        
        if (position.getPositionInterests() == null || position.getPositionInterests().isEmpty())
            return false;
        
        Set<Integer> studentInterests = new HashSet<>(studentInterestIds);
        Set<Integer> positionInterests = new HashSet<>();

        for (Interest interest : position.getPositionInterests()) 
            positionInterests.add(interest.getInterestId());

        double similarity = calculateJaccardSimilarity(studentInterests, positionInterests);
        
        return similarity > SIMILARITY_THRESHOLD;
    }

    @Override
    protected boolean checkIfInterestsMatch(SearchDto searchDto, Professor professor) {
        List<Integer> positionInterestIds = searchDto.getPositionInterestIds();

        if (positionInterestIds == null || positionInterestIds.isEmpty())
            return false;

        if (professor.getProfessorInterests() == null || professor.getProfessorInterests().isEmpty())
            return false;

        Set<Integer> positionInterests = new HashSet<>(positionInterestIds);
        Set<Integer> professorInterests = new HashSet<>();

        for (Interest interest : professor.getProfessorInterests())
            professorInterests.add(interest.getInterestId());

        double similarity = calculateJaccardSimilarity(positionInterests, professorInterests);
        
        return similarity > SIMILARITY_THRESHOLD;
    }

    
    private double calculateJaccardSimilarity(Set<Integer> set1, Set<Integer> set2){
        if (set1.isEmpty() && set2.isEmpty()) return 1;

        Set<Integer> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);

        Set<Integer> union = new HashSet<>(set1);
        union.addAll(set2);

        return (double) intersection.size() / union.size();
    }
    
}
