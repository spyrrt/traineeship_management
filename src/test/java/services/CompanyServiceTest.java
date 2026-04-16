package services;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import myy803.traineeshipmanagement.domainmodel.Company;
import myy803.traineeshipmanagement.dto.CompanyDto;
import myy803.traineeshipmanagement.mappers.ProfileMapper;
import myy803.traineeshipmanagement.services.impl.CompanyServiceImpl;

@ExtendWith(MockitoExtension.class)
class CompanyServiceTest {

    @Mock 
    private ProfileMapper<Company, String> profileMapper; 
    
    @InjectMocks 
    private CompanyServiceImpl companyService;

    private Company testCompany;
    private CompanyDto testCompanyDto;

    @BeforeEach
    void setUp() {
        testCompany = new Company();
        testCompany.setUsername("testcompany");
        testCompany.setCompanyName("Test Company");
        testCompany.setLocation("Ioannina");
        
        testCompanyDto = new CompanyDto();
        testCompanyDto.setUsername("testcompany");
        testCompanyDto.setFullName("Test Company");
        testCompanyDto.setLocation("Ioannina");
        
        ReflectionTestUtils.setField(companyService, "profileMapper", profileMapper);
    }

    @Test
    void saveCompanyProfile_shouldDelegateToParentMethod() {
        companyService.saveCompanyProfile(testCompanyDto);
        
        verify(profileMapper).save(any(Company.class));
    }

    @Test
    void retrieveCompanyProfile_shouldReturnCorrectDto() {
        when(profileMapper.findByUsername("testcompany"))
            .thenReturn(Optional.of(testCompany));
        
        CompanyDto result = companyService.retrieveCompanyProfile("testcompany");
        
        assertEquals("testcompany", result.getUsername());
        assertEquals("Test Company", result.getFullName());
        assertEquals("Ioannina", result.getLocation());
    }
}