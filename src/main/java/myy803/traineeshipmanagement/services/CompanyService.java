package myy803.traineeshipmanagement.services;

import myy803.traineeshipmanagement.dto.CompanyDto;

public interface CompanyService {
    public void saveCompanyProfile(CompanyDto companyDto);
    public CompanyDto retrieveCompanyProfile(String username);
}