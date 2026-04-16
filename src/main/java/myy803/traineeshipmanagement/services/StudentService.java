package myy803.traineeshipmanagement.services;

import java.util.List;

import myy803.traineeshipmanagement.domainmodel.Student;
import myy803.traineeshipmanagement.dto.StudentDto;

public interface StudentService {
    void saveStudentProfile(StudentDto studentDto);
    StudentDto retrieveStudentProfile(String username);
    List<StudentDto> getStudentsLookingForTraining();
    boolean doesAmExist(int am);
    Student findByAm(int am);
}
