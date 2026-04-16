package myy803.traineeshipmanagement.services.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import myy803.traineeshipmanagement.domainmodel.Interest;
import myy803.traineeshipmanagement.domainmodel.Skill;
import myy803.traineeshipmanagement.dto.AttributeDto;
import myy803.traineeshipmanagement.mappers.InterestMapper;
import myy803.traineeshipmanagement.mappers.SkillMapper;
import myy803.traineeshipmanagement.services.AttributeService;
import myy803.traineeshipmanagement.utils.AttributeType;

@Service
public class AttributeServiceImpl implements AttributeService {

    @Autowired
    private SkillMapper skillMapper;

    @Autowired
    private InterestMapper interestMapper;

    @Override
    public List<AttributeDto> getAllSkills() {
        List<AttributeDto> skillDtos = new ArrayList<>();
        List<Skill> skills = skillMapper.findAll();

        for (Skill skill : skills) {
            AttributeDto dto = new AttributeDto(skill.getSkillId(), skill.getName(), AttributeType.SKILL);
            skillDtos.add(dto);
        }
        return skillDtos;
    }

    @Override
    public List<AttributeDto> getAllInterests() {
        List<AttributeDto> interestDtos = new ArrayList<>();
        List<Interest> interests = interestMapper.findAll();

        for (Interest interest : interests) {
            AttributeDto dto = new AttributeDto(interest.getInterestId(), interest.getName(), AttributeType.INTEREST);
            interestDtos.add(dto);
        }
        return interestDtos;
    }
}
