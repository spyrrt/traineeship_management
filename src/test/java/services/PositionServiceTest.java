package services;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ContextConfiguration;

import myy803.traineeshipmanagement.domainmodel.Company;
import myy803.traineeshipmanagement.domainmodel.Position;
import myy803.traineeshipmanagement.domainmodel.Professor;
import myy803.traineeshipmanagement.domainmodel.Student;
import myy803.traineeshipmanagement.dto.PositionDto;
import myy803.traineeshipmanagement.mappers.CompanyMapper;
import myy803.traineeshipmanagement.mappers.PositionMapper;
import myy803.traineeshipmanagement.mappers.ProfessorMapper;
import myy803.traineeshipmanagement.mappers.StudentMapper;
import myy803.traineeshipmanagement.services.impl.PositionServiceImpl;

@SpringBootTest
@ContextConfiguration(classes = {PositionServiceImpl.class})
class PositionServiceTest {

    @MockBean 
    private CompanyMapper companyMapper;
    @MockBean 
    private PositionMapper positionMapper;
    @MockBean 
    private StudentMapper studentMapper;
    @MockBean 
    private ProfessorMapper professorMapper;
    
    @Autowired
    private PositionServiceImpl positionService;

    private Position testPosition;
    private PositionDto testPositionDto;
    private Company testCompany;
    private Student testStudent;
    private Professor testProfessor;

    @BeforeEach
    void setUp() {

        testCompany = new Company();
        testCompany.setUsername("testcompany");
        testCompany.setLocation("Test Location");

        testStudent = new Student();
        testStudent.setUsername("teststudent");
        testStudent.setLookingForTraining(true);

        testProfessor = new Professor();
        testProfessor.setUsername("testprofessor");

        testPosition = new Position();
        testPosition.setPositionId(1);
        testPosition.setTitle("Test Position");
        testPosition.setCompany(testCompany);
        testPosition.setDescription("Test Description");
        testPosition.setStartDate(LocalDate.now().plusDays(7));
        testPosition.setEndDate(LocalDate.now().plusMonths(6));
        testPosition.setLocation("Test Location");

        testPositionDto = new PositionDto(
            1, "Test Position", "testcompany", 
            null, null, "Test Description", 
            LocalDate.now().plusDays(7), LocalDate.now().plusMonths(6), "Test Location"
        );
    }

    @Test
    void listPositions_shouldReturnCompanyPositions() {
        when(companyMapper.findByUsername("testcompany")).thenReturn(Optional.of(testCompany));
        testCompany.getPositions().add(testPosition);

        List<PositionDto> result = positionService.listPositions("testcompany");

        assertEquals(1, result.size());
        assertEquals("Test Position", result.get(0).getTitle());
        verify(companyMapper).findByUsername("testcompany");
    }

    @Test
    void listPositions_shouldThrowWhenCompanyNotFound() {
        when(companyMapper.findByUsername("unknown")).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> positionService.listPositions("unknown"));
    }

    @Test
    void listAssignedPositions_shouldReturnOnlyAssignedPositions() {
        Position assignedPosition = new Position();
        assignedPosition.setTraineeUsername("student1");
        
        when(companyMapper.findByUsername("testcompany")).thenReturn(Optional.of(testCompany));
        when(positionMapper.findByCompanyUsernameAndTraineeUsernameIsNotNull("testcompany"))
            .thenReturn(List.of(assignedPosition));

        List<PositionDto> result = positionService.listAssignedPositions("testcompany");

        assertEquals(1, result.size());
        assertEquals("student1", result.get(0).getTraineeUsername());
    }

    @Test
    void listSupervisedPositions_shouldReturnProfessorSupervisedPositions() {
        Position supervisedPosition = new Position();
        supervisedPosition.setSupervisorUsername("testprofessor");
        
        when(professorMapper.findByUsername("testprofessor")).thenReturn(Optional.of(testProfessor));
        when(positionMapper.findBySupervisorUsername("testprofessor"))
            .thenReturn(List.of(supervisedPosition));

        List<PositionDto> result = positionService.listSupervisedPositions("testprofessor");

        assertEquals(1, result.size());
        assertEquals("testprofessor", result.get(0).getSupervisorUsername());
    }

    @Test
    void listInProgressPositions_shouldReturnActivePositions() {
        Position inProgressPosition = new Position();
        inProgressPosition.setCompanyUsername("company1");
        inProgressPosition.setTraineeUsername("student1");
        inProgressPosition.setSupervisorUsername("professor1");
        
        when(positionMapper.findByCompanyUsernameIsNotNullAndTraineeUsernameIsNotNullAndSupervisorUsernameIsNotNull())
            .thenReturn(List.of(inProgressPosition));

        List<PositionDto> result = positionService.listInProgressPositions();

        assertEquals(1, result.size());
        assertNotNull(result.get(0).getCompanyUsername());
        assertNotNull(result.get(0).getTraineeUsername());
        assertNotNull(result.get(0).getSupervisorUsername());
    }

    @Test
    void listAllAvailablePositions_shouldReturnUnassignedPositions() {
        Position availablePosition = new Position();
        availablePosition.setTraineeUsername(null);
        
        when(positionMapper.findByTraineeUsernameIsNull())
            .thenReturn(List.of(availablePosition));

        List<PositionDto> result = positionService.listAllAvailablePositions();

        assertEquals(1, result.size());
        assertNull(result.get(0).getTraineeUsername());
    }

    @Test
    void savePosition_shouldAddPositionToCompany() {
        when(companyMapper.findByUsername("testcompany")).thenReturn(Optional.of(testCompany));

        positionService.savePosition("testcompany", testPositionDto);

        verify(companyMapper).save(testCompany);
        assertEquals(1, testCompany.getPositions().size());
    }

    @Test
    @WithMockUser(username = "testcompany")
    void deletePosition_shouldRemovePosition() {
        when(positionMapper.findById(1)).thenReturn(Optional.of(testPosition));
        when(companyMapper.findByUsername("testcompany")).thenReturn(Optional.of(testCompany));
        testCompany.getPositions().add(testPosition);

        positionService.deletePosition(1);

        verify(positionMapper).delete(testPosition);
        verify(companyMapper).save(testCompany);
        assertTrue(testCompany.getPositions().isEmpty());
    }


    @Test
    void assignPositionToStudent_shouldUpdatePositionAndStudent() {
        when(positionMapper.findById(1)).thenReturn(Optional.of(testPosition));
        when(studentMapper.findByUsername("teststudent")).thenReturn(Optional.of(testStudent));

        positionService.assignPositionToStudent("teststudent", 1);

        assertEquals("teststudent", testPosition.getTraineeUsername());
        assertFalse(testStudent.isLookingForTraining());
        verify(positionMapper).save(testPosition);
        verify(studentMapper).save(testStudent);
    }

    @Test
    void assignProfessorToPosition_shouldUpdatePositionAndProfessor() {
        when(positionMapper.findById(1)).thenReturn(Optional.of(testPosition));
        when(professorMapper.findByUsername("testprofessor")).thenReturn(Optional.of(testProfessor));

        positionService.assignProfessorToPosition("testprofessor", 1);

        assertEquals("testprofessor", testPosition.getSupervisorUsername());
        verify(positionMapper).save(testPosition);
        verify(professorMapper).save(testProfessor);
    }

    @Test
    void getPositionById_shouldReturnPositionDto() {
        when(positionMapper.findById(1)).thenReturn(Optional.of(testPosition));

        PositionDto result = positionService.getPositionById(1);

        assertEquals(1, result.getPositionId());
        assertEquals("Test Position", result.getTitle());
    }

    @Test
    void getAssignedPosition_shouldReturnStudentPosition() {
        when(positionMapper.findByTraineeUsername("teststudent"))
            .thenReturn(Optional.of(testPosition));

        PositionDto result = positionService.getAssignedPosition("teststudent");

        assertNotNull(result);
        assertEquals(1, result.getPositionId());
    }

    @Test
    void getAssignedPosition_shouldReturnNullWhenNoPosition() {
        when(positionMapper.findByTraineeUsername("teststudent"))
            .thenReturn(Optional.empty());

        PositionDto result = positionService.getAssignedPosition("teststudent");

        assertNull(result);
    }

}