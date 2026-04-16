package services;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import myy803.traineeshipmanagement.domainmodel.Committee;
import myy803.traineeshipmanagement.dto.CommitteeDto;
import myy803.traineeshipmanagement.mappers.ProfileMapper;
import myy803.traineeshipmanagement.services.impl.CommitteeServiceImpl;

@ExtendWith(MockitoExtension.class)
class CommitteeServiceTest {
    
    @Mock 
    ProfileMapper<Committee, String> profileMapper;

    @InjectMocks 
    private CommitteeServiceImpl committeeService;

    private Committee testCommittee;
    private CommitteeDto testCommitteeDto;

    @BeforeEach
    void setUp() {
        testCommittee = new Committee();
        testCommittee.setUsername("testcommittee");
        testCommittee.setFullName("Test Committee");

        testCommitteeDto = new CommitteeDto();
        testCommitteeDto.setUsername("testcommittee");
        testCommitteeDto.setFullName("Test Committee");

        ReflectionTestUtils.setField(committeeService, "profileMapper", profileMapper);
    }

    @Test
    void saveCommitteeProfile_shouldDelegateToParentMethod() {
        committeeService.saveCommitteeProfile(testCommitteeDto);

        verify(profileMapper).save(any(Committee.class));
    }

    @Test
    void retrieveCommitteeProfile_shouldReturnCorrectDto() {
        when(profileMapper.findByUsername("testcommittee"))
            .thenReturn(Optional.of(testCommittee));
        
        CommitteeDto result = committeeService.retrieveCommitteeProfile("testcommittee");
        
        assertEquals("testcommittee", result.getUsername());
        assertEquals("Test Committee", result.getFullName());
    }
}