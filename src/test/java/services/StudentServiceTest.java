package services;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import myy803.traineeshipmanagement.domainmodel.Student;
import myy803.traineeshipmanagement.dto.StudentDto;
import myy803.traineeshipmanagement.mappers.ProfileMapper;
import myy803.traineeshipmanagement.mappers.StudentMapper;
import myy803.traineeshipmanagement.services.impl.StudentServiceImpl;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentMapper studentMapper;
    @Mock
    private ProfileMapper<Student, String> profileMapper;

    @InjectMocks
    private StudentServiceImpl studentService;

    private Student testStudent;
    private StudentDto testStudentDto;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(studentService, "profileMapper", profileMapper);
        
        testStudent = new Student();
        testStudent.setUsername("teststudent");
        testStudent.setAm(12345);
        testStudent.setLookingForTraining(true);

        testStudentDto = new StudentDto();
        testStudentDto.setUsername("teststudent");
        testStudentDto.setAm(12345);
        testStudentDto.setLookingForTraining(true);
    }

    @Test
    void saveStudentProfile_shouldDelegateToParentMethod() {
        studentService.saveStudentProfile(testStudentDto);
        
        verify(profileMapper).save(any(Student.class));
    }

    @Test
    void retrieveStudentProfile_shouldReturnCorrectDto() {
        when(profileMapper.findByUsername("teststudent"))
            .thenReturn(Optional.of(testStudent));
        
        StudentDto result = studentService.retrieveStudentProfile("teststudent");
        
        assertEquals("teststudent", result.getUsername());
        assertEquals(12345, result.getAm());
        assertTrue(result.isLookingForTraining());
    }

    @Test
    void getStudentsLookingForTraining_shouldReturnFilteredList() {
        Student activeStudent = new Student();
        activeStudent.setLookingForTraining(true);
        Student inactiveStudent = new Student();
        inactiveStudent.setLookingForTraining(false);

        when(studentMapper.findByLookingForTrainingTrue())
            .thenReturn(Arrays.asList(activeStudent));
        
        List<StudentDto> results = studentService.getStudentsLookingForTraining();
        
        assertEquals(1, results.size());
        verify(studentMapper).findByLookingForTrainingTrue();
    }

    @Test
    void doesAmExist_shouldReturnTrueWhenExists() {
        when(studentMapper.existsByAm(12345)).thenReturn(true);
        
        assertTrue(studentService.doesAmExist(12345));
    }

    @Test
    void doesAmExist_shouldReturnFalseWhenMissing() {
        when(studentMapper.existsByAm(99999)).thenReturn(false);
        
        assertFalse(studentService.doesAmExist(99999));
    }

    @Test
    void getStudentsLookingForTraining_shouldReturnEmptyListWhenNoneFound() {
        when(studentMapper.findByLookingForTrainingTrue())
            .thenReturn(List.of());
        
        List<StudentDto> results = studentService.getStudentsLookingForTraining();
        
        assertTrue(results.isEmpty());
    }
}