package myy803.traineeshipmanagement.domainmodel;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import myy803.traineeshipmanagement.dto.PositionDto;

@Entity
@Table(name="positions")
public class Position {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="position_id")
    private int positionId;

    @Column(name="title")
    private String title;

    @Column(name="company_username", insertable=false, updatable=false)
    private String companyUsername;

    @Column(name="trainee_username")
    private String traineeUsername;

    @Column(name="supervisor_username")
    private String supervisorUsername;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name="start_date")
    private LocalDate startDate;

    @Column(name="end_date")
    private LocalDate endDate;

    @Column(name="location", nullable = false, length = 255)
    private String location;

    @ManyToMany(fetch = FetchType.EAGER,
        cascade = {CascadeType.PERSIST,CascadeType.MERGE,CascadeType.REFRESH,CascadeType.REMOVE})
    @JoinTable(
        name = "position_skills",
        joinColumns = @JoinColumn(
            name = "position_id", referencedColumnName = "position_id"
        ),
        inverseJoinColumns = @JoinColumn(
            name = "skill_id", referencedColumnName = "skill_id"
        )
    )
    private List<Skill> positionSkills;

    @ManyToMany(fetch = FetchType.EAGER,
        cascade = {CascadeType.PERSIST,CascadeType.MERGE,CascadeType.REFRESH,CascadeType.REMOVE})
    @JoinTable(
        name = "position_interests",
        joinColumns = @JoinColumn(
            name = "position_id", referencedColumnName = "position_id"
        ),
        inverseJoinColumns = @JoinColumn(
            name = "interest_id", referencedColumnName = "interest_id"
        )
    )
    private List<Interest> positionInterests;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "company_username", referencedColumnName = "username"
    )
    private Company company;

    public Position() {
        positionSkills = new ArrayList<>();
        positionInterests = new ArrayList<>();
    }

    public Position(int positionId, String title, 
                    String companyUsername, String traineeUsername, String supervisorUsername,
                    String description, LocalDate startDate, LocalDate endDate, String location,
                    List<Skill> positionSkills, List<Interest> positionInterests) {
        this.positionId = positionId;
        this.title = title;
        this.companyUsername = companyUsername;
        this.traineeUsername = traineeUsername;
        this.supervisorUsername = supervisorUsername;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
        this.location = location;
        this.positionSkills = positionSkills != null ? new ArrayList<>(positionSkills) : new ArrayList<>();
        this.positionInterests = positionInterests != null ? new ArrayList<>(positionInterests) : new ArrayList<>();
    }

    public PositionDto builPositionDto() {
        PositionDto positionDto = new PositionDto(positionId, title, companyUsername,
                traineeUsername, supervisorUsername, description, startDate, endDate, location);
        positionDto.setPositionInterests(positionInterests);
        positionDto.setPositionSkills(positionSkills);
        return positionDto;
    }

    public int getPositionId() {
        return positionId;
    }
    
    public void setPositionId(int positionId) {
        this.positionId = positionId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getCompanyUsername() {
        return companyUsername;
    }
    
    public void setCompanyUsername(String companyUsername) {
        this.companyUsername = companyUsername;
    }
    
    public String getTraineeUsername() {
        return traineeUsername;
    }
    
    public void setTraineeUsername(String traineeUsername) {
        this.traineeUsername = traineeUsername;
    }

    public String getSupervisorUsername() {
        return supervisorUsername;
    }
    
    public void setSupervisorUsername(String supervisorUsername) {
        this.supervisorUsername = supervisorUsername;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public LocalDate getStartDate() {
        return startDate;
    }
    
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
    
    public LocalDate getEndDate() {
        return endDate;
    }
    
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public List<Skill> getPositionSkills() {
        return positionSkills;
    }

    public void setPositionSkills(List<Skill> skills) {
        if (skills == null) {
            this.positionSkills = new ArrayList<>();
        } else {
            this.positionSkills = new ArrayList<>(skills);
        }
    }

    public List<Interest> getPositionInterests() {
        return positionInterests;
    }

    public void setPositionInterests(List<Interest> interests) {
        if (interests == null) {
            this.positionInterests = new ArrayList<>();
        } else {
            this.positionInterests = new ArrayList<>(interests);
        }
    }
    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
        if (company != null && (this.location == null || this.location.isEmpty())) {
            this.location = company.getLocation();
        }
    }

    public void clear() {
        positionInterests.clear();
        positionSkills.clear();
    }
}