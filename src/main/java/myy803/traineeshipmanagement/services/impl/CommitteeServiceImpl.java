package myy803.traineeshipmanagement.services.impl;

import org.springframework.stereotype.Service;

import myy803.traineeshipmanagement.domainmodel.Committee;
import myy803.traineeshipmanagement.dto.CommitteeDto;
import myy803.traineeshipmanagement.services.CommitteeService;
import myy803.traineeshipmanagement.services.ProfileService;

@Service
public class CommitteeServiceImpl extends ProfileService<Committee, CommitteeDto> implements CommitteeService {

    @Override
    protected Committee createNewEntity(Class<Committee> entityClass) {
        return new Committee();
    }

    @Override
    protected void buildProfile(CommitteeDto committeeDto, Committee committee) {
        committeeDto.buildCommitteeProfile(committee);
    }

    @Override
    protected CommitteeDto createNewDto(Class<CommitteeDto> dtoClass) {
        return new CommitteeDto();
    }

    @Override
    protected CommitteeDto buildDto(Committee committee) {
        return committee.buildCommitteeDto();
    }

    @Override
    public void saveCommitteeProfile(CommitteeDto committeeDto) {
        saveProfile(committeeDto, Committee.class);
    }

    @Override
    public CommitteeDto retrieveCommitteeProfile(String username) {
        return retrieveProfile(username, CommitteeDto.class);
    }
}