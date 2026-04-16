package myy803.traineeshipmanagement.mappers;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import myy803.traineeshipmanagement.domainmodel.Student;

public interface StudentMapper extends ProfileMapper<Student, String>, JpaRepository<Student, String> {
    List<Student> findByLookingForTrainingTrue();
    boolean existsByAm(Integer am);
    Student findByAm(Integer am);
}