package myy803.traineeshipmanagement.services;

import myy803.traineeshipmanagement.dto.CommitteeDto;

public interface CommitteeService {
    public void saveCommitteeProfile(CommitteeDto committeeDto);
    public CommitteeDto retrieveCommitteeProfile(String username);
}