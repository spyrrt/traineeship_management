package services;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import myy803.traineeshipmanagement.domainmodel.Interest;
import myy803.traineeshipmanagement.domainmodel.Skill;
import myy803.traineeshipmanagement.dto.AttributeDto;
import myy803.traineeshipmanagement.mappers.InterestMapper;
import myy803.traineeshipmanagement.mappers.SkillMapper;
import myy803.traineeshipmanagement.services.impl.AttributeServiceImpl;
import myy803.traineeshipmanagement.utils.AttributeType;

@ExtendWith(MockitoExtension.class)
class AttributeServiceTest {
    
    @Mock 
    private InterestMapper interestMapper;

    @Mock 
    private SkillMapper skillMapper;
    
    @InjectMocks 
    private AttributeServiceImpl attributeService;

    private Interest interest1, interest2;
    private Skill skill1, skill2;

    @BeforeEach
    void setUp() {
        interest1 = new Interest();
        interest1.setInterestId(1);
        interest1.setName("Interest1");

        interest2 = new Interest();
        interest2.setInterestId(2);
        interest2.setName("Interest2");

        skill1 = new Skill();
        skill1.setSkillId(1);
        skill1.setName("Skill1");

        skill2 = new Skill();
        skill2.setSkillId(2);
        skill2.setName("Skill2");
    }

    @Test
    void getAllInterests_shouldReturnAllInterestDtos() {
        List<Interest> interests = Arrays.asList(interest1, interest2);
        when(interestMapper.findAll()).thenReturn(interests);

        List<AttributeDto> result = attributeService.getAllInterests();

        assertEquals(2, result.size());
        assertEquals("Interest1", result.get(0).getName());
        assertEquals(AttributeType.INTEREST, result.get(0).getType());
        verify(interestMapper).findAll();
    }

    @Test
    void getAllSkills_shouldReturnAllSkillDtos() {
        List<Skill> skills = Arrays.asList(skill1, skill2);
        when(skillMapper.findAll()).thenReturn(skills);

        List<AttributeDto> result = attributeService.getAllSkills();

        assertEquals(2, result.size());
        assertEquals("Skill1", result.get(0).getName());
        assertEquals(AttributeType.SKILL, result.get(0).getType());
        verify(skillMapper).findAll();
    }
}
