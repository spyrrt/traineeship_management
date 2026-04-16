package services;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import myy803.traineeshipmanagement.domainmodel.Professor;
import myy803.traineeshipmanagement.dto.ProfessorDto;
import myy803.traineeshipmanagement.mappers.ProfessorMapper;
import myy803.traineeshipmanagement.mappers.ProfileMapper;
import myy803.traineeshipmanagement.services.impl.ProfessorServiceImpl;

@ExtendWith(MockitoExtension.class)
class ProfessorServiceTest {
    
    @Mock 
    ProfileMapper<Professor, String> profileMapper;
    @Mock
    private ProfessorMapper professorMapper;

    @InjectMocks
    private ProfessorServiceImpl professorService;

    private Professor testProfessor;
    private ProfessorDto testProfessorDto;

    @BeforeEach
    void setUp() {
        testProfessor = new Professor();
        testProfessor.setUsername("testprofessor");
        testProfessor.setFullName("Test Professor");

        testProfessorDto = new ProfessorDto();
        testProfessorDto.setUsername("testprofessor");
        testProfessorDto.setFullName("Test Professor");

        ReflectionTestUtils.setField(professorService, "professorMapper", professorMapper);
        ReflectionTestUtils.setField(professorService, "profileMapper", profileMapper);
    }

    @Test
    void saveProfessorProfile_shouldDelegateToParentMethod() {
        professorService.saveProfessorProfile(testProfessorDto);

        verify(profileMapper).save(any(Professor.class));
    }

    @Test
    void retrieveProfessorProfile_shouldReturnCorrectDto() {
        when(profileMapper.findByUsername("testprofessor"))
            .thenReturn(Optional.of(testProfessor));
        
        ProfessorDto result = professorService.retrieveProfessorProfile("testprofessor");
        
        assertEquals("testprofessor", result.getUsername());
        assertEquals("Test Professor", result.getFullName());
    }

    @Test
    void getAllProfessors_shouldReturnListOfProfessorDtos() {
        Professor professor1 = new Professor();
        professor1.setUsername("prof1");
        professor1.setFullName("Professor One");
        
        Professor professor2 = new Professor();
        professor2.setUsername("prof2");
        professor2.setFullName("Professor Two");
        
        List<Professor> professors = List.of(professor1, professor2);
        
        when(professorMapper.findAll()).thenReturn(professors);
        
        List<ProfessorDto> result = professorService.getAllProfessors();
        
        assertEquals(2, result.size());
        assertEquals("prof1", result.get(0).getUsername());
        assertEquals("Professor One", result.get(0).getFullName());
        assertEquals("prof2", result.get(1).getUsername());
        assertEquals("Professor Two", result.get(1).getFullName());
        
        verify(professorMapper).findAll();
    }
}
