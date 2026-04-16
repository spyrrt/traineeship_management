package myy803.traineeshipmanagement.services.impl;

import org.springframework.stereotype.Service;

import myy803.traineeshipmanagement.domainmodel.Company;
import myy803.traineeshipmanagement.dto.CompanyDto;
import myy803.traineeshipmanagement.services.CompanyService;
import myy803.traineeshipmanagement.services.ProfileService;

@Service
public class CompanyServiceImpl extends ProfileService<Company, CompanyDto> implements CompanyService {

    @Override
    protected Company createNewEntity(Class<Company> entityClass) {
        return new Company();
    }

    @Override
    protected void buildProfile(CompanyDto companyDto, Company company) {
        companyDto.buildCompanyProfile(company);
    }

    @Override
    protected CompanyDto createNewDto(Class<CompanyDto> dtoClass) {
        return new CompanyDto();
    }

    @Override
    protected CompanyDto buildDto(Company company) {
        return company.buildCompanyDto();
    }

    @Override
    public void saveCompanyProfile(CompanyDto companyDto) {
        saveProfile(companyDto, Company.class);
    }

    @Override
    public CompanyDto retrieveCompanyProfile(String username) {
        return retrieveProfile(username, CompanyDto.class);
    }
}