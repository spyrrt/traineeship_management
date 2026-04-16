package myy803.traineeshipmanagement.domainmodel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import myy803.traineeshipmanagement.dto.CommitteeDto;

@Entity
@Table(name="committee")
public class Committee {
    @Id 
    @Column(name="username")
    private String username;

    @Column(name="full_name")
    private String fullName;

    public Committee() {}

    public Committee(String username, String fullName) {
        this.username = username;
        this.fullName = fullName;
    }

    public CommitteeDto buildCommitteeDto() {
        CommitteeDto committeeDto = new CommitteeDto(username, fullName);
        return committeeDto;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
}
