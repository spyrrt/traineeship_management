package services;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import myy803.traineeshipmanagement.TraineeshipManagementApplication;
import myy803.traineeshipmanagement.domainmodel.Interest;
import myy803.traineeshipmanagement.domainmodel.Position;
import myy803.traineeshipmanagement.domainmodel.Professor;
import myy803.traineeshipmanagement.domainmodel.Skill;
import myy803.traineeshipmanagement.dto.PositionDto;
import myy803.traineeshipmanagement.dto.ProfessorDto;
import myy803.traineeshipmanagement.dto.SearchDto;
import myy803.traineeshipmanagement.mappers.PositionMapper;
import myy803.traineeshipmanagement.mappers.ProfessorMapper;
import myy803.traineeshipmanagement.services.impl.SearchServiceImpl;

@SpringBootTest(classes = TraineeshipManagementApplication.class)
class SearchServiceTest {

    @MockBean
    private PositionMapper positionMapper;
    @MockBean
    private ProfessorMapper professorMapper;
    
    @Autowired
    private SearchServiceImpl searchService;

    private SearchDto searchDto;
    private Position testPosition;
    private Professor testProfessor;

    @BeforeEach
    void setUp() {
        searchDto = new SearchDto();
        
        testPosition = new Position();
        testPosition.setPositionId(1);
        testPosition.setTitle("Test Position");
        testPosition.setLocation("Test Location");
        testPosition.setStartDate(LocalDate.now().plusDays(7));
        testPosition.setEndDate(LocalDate.now().plusMonths(6));
        
        testProfessor = new Professor();
        testProfessor.setUsername("prof1");
        testProfessor.setFullName("Professor One");
        
        when(positionMapper.findByPositionSkills_SkillIdIn(anyList()))
            .thenReturn(Collections.singletonList(testPosition));
        when(professorMapper.findAll())
            .thenReturn(Collections.singletonList(testProfessor));
        when(positionMapper.findById(anyInt())).thenReturn(Optional.of(testPosition));
    }
    
    @Test
    void ssearchPositions_shouldReturnPositionMatchingAllCriteria() {
        searchDto.setSelectedStrategy("Exact");
        searchDto.setStudentSkills(List.of(1));
        searchDto.setStudentInterestIds(List.of(1));
        searchDto.setPreferredLocation("Test Location");
        
        Interest interest = new Interest();
        interest.setInterestId(1);
        testPosition.setPositionInterests(List.of(interest));
        
        List<PositionDto> exactResults = searchService.searchPositions(searchDto);

        searchDto.setSelectedStrategy("Approximate");
        List<PositionDto> approximateResults = searchService.searchPositions(searchDto);
        
        assertEquals(1, exactResults.size());
        assertEquals("Test Position", exactResults.get(0).getTitle());

        assertEquals(1, approximateResults.size());
        assertEquals("Test Position", approximateResults.get(0).getTitle());
    }

    @Test
    void searchPositions_shouldFilterBySkills() {
        searchDto.setSelectedStrategy("Exact");
        searchDto.setStudentSkills(List.of(1, 2));
        
        Skill skill1 = new Skill();
        skill1.setSkillId(1);
        Skill skill2 = new Skill();
        skill2.setSkillId(2);
        testPosition.setPositionSkills(List.of(skill1, skill2));
        
        List<PositionDto> exactResults = searchService.searchPositions(searchDto);

        searchDto.setSelectedStrategy("Approximate");
        List<PositionDto> approximateResults = searchService.searchPositions(searchDto);
        
        assertEquals(1, exactResults.size());
        assertEquals(1, approximateResults.size());
    }

    @Test
    void searchPositions_shouldFilterByLocation() {
        searchDto.setSelectedStrategy("Exact");
        searchDto.setStudentSkills(List.of(1));
        searchDto.setPreferredLocation("Test Location"); 
        
        testPosition.setLocation("Test Location");
        
        List<PositionDto> exactResults = searchService.searchPositions(searchDto);

        searchDto.setSelectedStrategy("Approximate");
        List<PositionDto> approximateResults = searchService.searchPositions(searchDto);
        
        assertEquals(1, exactResults.size());
        assertEquals(1, approximateResults.size());
    }

    @Test
    void searchPositions_shouldRejectWhenStudentLacksRequiredSkills() {
        searchDto.setSelectedStrategy("Exact");
        searchDto.setStudentSkills(List.of(1)); 

        Skill skill1 = new Skill();
        skill1.setSkillId(1);
        Skill skill2 = new Skill();
        skill2.setSkillId(2);

        testPosition.setPositionSkills(List.of(skill1, skill2)); 

        List<PositionDto> exactResults = searchService.searchPositions(searchDto);

        searchDto.setSelectedStrategy("Approximate");
        List<PositionDto> approximateResults = searchService.searchPositions(searchDto);

        assertTrue(exactResults.isEmpty()); 
        assertTrue(approximateResults.isEmpty()); 
    }

    @Test
    void searchPositions_shouldNotMatchWhenJaccardSimilarityBelowThreshold() {
        searchDto.setSelectedStrategy("Approximate");
        searchDto.setStudentSkills(List.of(1));
        
        searchDto.setStudentInterestIds(List.of(1, 2, 3)); 
        
        Interest interest2 = new Interest();
        interest2.setInterestId(2);
        Interest interest4 = new Interest();
        interest4.setInterestId(4);
        testPosition.setPositionInterests(List.of(interest2, interest4));
        
        List<PositionDto> results = searchService.searchPositions(searchDto);

        //0.25 < 0.3
        assertTrue(results.isEmpty());
    }

    @Test
    void searchPositions_shouldMatchWhenJaccardSimilarityAboveThreshold() {
        searchDto.setSelectedStrategy("Approximate");
        searchDto.setStudentSkills(List.of(1));
        
        searchDto.setStudentInterestIds(List.of(1, 2, 3)); 
        
        Interest interest1 = new Interest();
        interest1.setInterestId(1);
        Interest interest2 = new Interest();
        interest2.setInterestId(2);
        Interest interest4 = new Interest();
        interest4.setInterestId(4);
        testPosition.setPositionInterests(List.of(interest1, interest2, interest4));

        List<PositionDto> results = searchService.searchPositions(searchDto);
        
        //0.5 > 0.3
        assertEquals(1, results.size());
    }
    
    @Test
    void searchProfessors_shouldUseExactStrategy() {
        searchDto.setSelectedStrategy("Exact");
        searchDto.setPositionInterestIds(List.of(1, 2)); 
        
        Interest interest1 = new Interest();
        interest1.setInterestId(1);
        Interest interest2 = new Interest();
        interest2.setInterestId(2);
        testProfessor.setProfessorInterests(List.of(interest1, interest2));
        
        List<ProfessorDto> results = searchService.searchProfessors(searchDto);
        
        assertEquals(1, results.size());
        assertEquals("prof1", results.get(0).getUsername());
    }

    @Test
    void searchProfessors_shouldUseApproximateStrategy() {
        searchDto.setSelectedStrategy("Approximate");
        searchDto.setPositionInterestIds(List.of(1, 2, 3)); 

        Interest interest1 = new Interest();
        interest1.setInterestId(1);
        Interest interest2 = new Interest();
        interest2.setInterestId(2);
        Interest interest4 = new Interest();
        interest4.setInterestId(4);
        testProfessor.setProfessorInterests(List.of(interest1, interest2, interest4));
        
        List<ProfessorDto> results = searchService.searchProfessors(searchDto);
        
        assertEquals(1, results.size());
    }

    @Test
    void searchProfessors_shouldCalculateWorkloadFromSupervisedPositions() {
        searchDto.setSelectedStrategy("Exact");
        
        Professor professorWithTwoPositions = new Professor();
        professorWithTwoPositions.setUsername("busy_prof");
        professorWithTwoPositions.setFullName("Busy Professor");
        Position pos1 = new Position();
        Position pos2 = new Position();
        professorWithTwoPositions.assign(pos1);
        professorWithTwoPositions.assign(pos2);
        
        Professor professorWithOnePosition = new Professor();
        professorWithOnePosition.setUsername("available_prof");
        professorWithOnePosition.setFullName("Available Professor");
        Position pos3 = new Position();
        professorWithOnePosition.assign(pos3);
        
        when(professorMapper.findAll())
            .thenReturn(List.of(professorWithTwoPositions, professorWithOnePosition));
        
        List<ProfessorDto> results = searchService.searchProfessors(searchDto);
        
        assertEquals(1, results.size());
        assertEquals("available_prof", results.get(0).getUsername());
    }

    @Test
    void searchProfessors_shouldReturnMultipleProfessorsWithSameMinWorkload() {
        searchDto.setSelectedStrategy("Exact");
        
        Professor professor1 = new Professor();
        professor1.setUsername("prof1");
        professor1.setFullName("Professor One");
        Position pos1 = new Position();
        professor1.assign(pos1);
        
        Professor professor2 = new Professor();
        professor2.setUsername("prof2");
        professor2.setFullName("Professor Two");
        Position pos2 = new Position();
        professor2.assign(pos2);
        
        Professor busyProfessor = new Professor();
        busyProfessor.setUsername("busy_prof");
        busyProfessor.setFullName("Busy Professor");
        Position pos3 = new Position();
        Position pos4 = new Position();
        busyProfessor.assign(pos3);
        busyProfessor.assign(pos4);
        
        when(professorMapper.findAll())
            .thenReturn(List.of(professor1, professor2, busyProfessor));
        
        List<ProfessorDto> results = searchService.searchProfessors(searchDto);
        
        assertEquals(2, results.size());
        assertTrue(results.stream().anyMatch(p -> p.getUsername().equals("prof1")));
        assertTrue(results.stream().anyMatch(p -> p.getUsername().equals("prof2")));
    }

    @Test
    void searchProfessors_shouldReturnAllWhenNoWorkload() {
        searchDto.setSelectedStrategy("Exact");
        
        Professor professor1 = new Professor();
        professor1.setUsername("prof1");
        professor1.setFullName("Professor One");
        
        Professor professor2 = new Professor();
        professor2.setUsername("prof2");
        professor2.setFullName("Professor Two");
        
        when(professorMapper.findAll())
            .thenReturn(List.of(professor1, professor2));
        
        List<ProfessorDto> results = searchService.searchProfessors(searchDto);
        
        assertEquals(2, results.size());
    }
    
    @Test
    void searchPositions_shouldReturnEmptyWhenNoSkills() {
        searchDto.setSelectedStrategy("Exact");
        
        List<PositionDto> results = searchService.searchPositions(searchDto);
        
        assertTrue(results.isEmpty());
    }

    @Test
    void searchPositions_shouldIgnoreAssignedPositions() {
        searchDto.setSelectedStrategy("Exact");
        searchDto.setStudentSkills(List.of(1));
        
        testPosition.setTraineeUsername("assigned");
        
        List<PositionDto> results = searchService.searchPositions(searchDto);
        
        assertTrue(results.isEmpty());
    }
}