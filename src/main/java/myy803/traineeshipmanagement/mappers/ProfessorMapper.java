package myy803.traineeshipmanagement.mappers;

import org.springframework.data.jpa.repository.JpaRepository;

import myy803.traineeshipmanagement.domainmodel.Professor;

public interface ProfessorMapper extends ProfileMapper<Professor, String>, JpaRepository<Professor, String> {

}