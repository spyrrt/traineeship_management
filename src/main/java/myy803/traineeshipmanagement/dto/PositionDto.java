package myy803.traineeshipmanagement.dto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import myy803.traineeshipmanagement.domainmodel.Interest;
import myy803.traineeshipmanagement.domainmodel.Position;
import myy803.traineeshipmanagement.domainmodel.Skill;

public class PositionDto {

    private int positionId;
    private String title;
    private String companyUsername;
    private String traineeUsername;
    private String supervisorUsername;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private String location;
	private List<Skill> positionSkills;
	private List<Interest> positionInterests;

    public PositionDto() {
        positionSkills = new ArrayList<>();
        positionInterests = new ArrayList<>();
    }

    public PositionDto(int positionId, String title, 
                        String companyUsername, String traineeUsername, String supervisorUsername,
                        String description, LocalDate startDate, LocalDate endDate, String location) {
		this.positionId = positionId;
        this.title = title;
        this.companyUsername = companyUsername;
        this.traineeUsername = traineeUsername;
        this.supervisorUsername = supervisorUsername;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
        this.location = location;
		this.positionSkills = new ArrayList<>();
		this.positionInterests = new ArrayList<>();
	}

    public Position buildPosition() {
        Position position = new Position();
        position.setPositionId(positionId);
        position.setTitle(title);
        position.setCompanyUsername(companyUsername);
        position.setTraineeUsername(traineeUsername);
        position.setSupervisorUsername(supervisorUsername);
        position.setDescription(description);
        position.setStartDate(startDate);
        position.setEndDate(endDate);
        position.setLocation(location);

        position.setPositionSkills(positionSkills);
        position.setPositionInterests(positionInterests);

        this.toString();
        return position;
    }

    @Override
    public String toString() {
        return "PositionDto [positionId=" + positionId + ", title=" + title + ", companyUsername=" + companyUsername
                + ", traineeUsername=" + traineeUsername + ", supervisorUsername=" + supervisorUsername 
                + ", startDate=" + startDate + ", endDate=" + endDate
                + ", location=" + location
                + ", positionInterests=(" + formatList(positionInterests) + 
                "), positionSkills=(" + formatList(positionSkills) + ")]";
    }

    private <T> String formatList(List<T> list) {
        if (list == null || list.isEmpty()) {
            return "No items";
        }
    
        String result = "";
        for (int i = 0; i < list.size(); i++) {
            result += list.get(i).toString();
            if (i < list.size() - 1) {
                result += ", ";
            }
        }
        return result;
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

    public void setLocation(String location) {
        this.location = location;
    }

    public String getLocation() {
        return location;
    }

    public List<Skill> getPositionSkills() {
        return positionSkills;
    }

    public void setPositionSkills(List<Skill> positionSkills) {
        this.positionSkills = positionSkills;
    }

    public List<Interest> getPositionInterests() {
        return positionInterests;
    }

    public void setPositionInterests(List<Interest> positionInterests) {
        this.positionInterests = positionInterests;
    }
}
