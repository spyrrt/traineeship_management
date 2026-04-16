package myy803.traineeshipmanagement.dto;

import myy803.traineeshipmanagement.domainmodel.Committee;

public class CommitteeDto extends ProfileDto{

    public CommitteeDto() {
        super();
    }

    public CommitteeDto(String username, String fullName) {
        super(username, fullName);
    }

    public void buildCommitteeProfile(Committee committee) {
        committee.setUsername(getUsername());
        committee.setFullName(getFullName());
        this.toString();
    }

    @Override
    public String toString() {
        return "CommitteeDto [username=" + getUsername() + ", fullName=" + getFullName() + "]";
    }

}
