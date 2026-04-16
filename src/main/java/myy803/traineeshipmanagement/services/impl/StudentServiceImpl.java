package myy803.traineeshipmanagement.services.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import myy803.traineeshipmanagement.domainmodel.Student;
import myy803.traineeshipmanagement.dto.StudentDto;
import myy803.traineeshipmanagement.mappers.StudentMapper;
import myy803.traineeshipmanagement.services.ProfileService;
import myy803.traineeshipmanagement.services.StudentService;

@Service
public class StudentServiceImpl extends ProfileService<Student, StudentDto> implements StudentService {

    @Autowired
    StudentMapper studentMapper;

    @Override
    protected Student createNewEntity(Class<Student> entityClass) {
        return new Student();
    }

    @Override
    protected void buildProfile(StudentDto studentDto, Student student) {
        studentDto.buildStudentProfile(student);
    }

    @Override
    protected StudentDto createNewDto(Class<StudentDto> dtoClass) {
        return new StudentDto();
    }

    @Override
    protected StudentDto buildDto(Student student) {
        return student.buildStudentDto();
    }

    @Override
    public void saveStudentProfile(StudentDto studentDto) {
        saveProfile(studentDto, Student.class);
    }

    @Override
    public StudentDto retrieveStudentProfile(String username) {
        return retrieveProfile(username, StudentDto.class);
    }

    @Override
    public List<StudentDto> getStudentsLookingForTraining() {
        List<Student> students = studentMapper.findByLookingForTrainingTrue();
        
        List<StudentDto> studentDtos = new ArrayList<>();
        for (Student student : students) {
            studentDtos.add(student.buildStudentDto());
        }
        return studentDtos;
    }

    @Override
    public boolean doesAmExist(int am) {
        return studentMapper.existsByAm(am);
    }
    @Override
    public Student findByAm(int am) {
        return studentMapper.findByAm(am);
    }
    
}