package myy803.traineeshipmanagement.mappers;

import org.springframework.data.jpa.repository.JpaRepository;

import myy803.traineeshipmanagement.domainmodel.Company;

public interface CompanyMapper extends ProfileMapper<Company, String>, JpaRepository<Company, String> {

}
