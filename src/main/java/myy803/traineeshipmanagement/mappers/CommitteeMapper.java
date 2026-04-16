package myy803.traineeshipmanagement.mappers;

import org.springframework.data.jpa.repository.JpaRepository;

import myy803.traineeshipmanagement.domainmodel.Committee;

public interface CommitteeMapper extends ProfileMapper<Committee, String>, JpaRepository<Committee, String> {

}
