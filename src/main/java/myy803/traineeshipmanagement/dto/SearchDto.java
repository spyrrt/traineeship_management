package myy803.traineeshipmanagement.dto;

import java.util.ArrayList;
import java.util.List;


public class SearchDto {
    
    private String preferredLocation;
    private List<Integer> studentSkillIds;
    private List<Integer> studentInterestIds;

    private List<Integer> positionInterestIds;

    private List<String> searchStrategies;
	private String selectedStrategy; 

    public SearchDto() {
        studentSkillIds = new ArrayList<>();
        studentInterestIds = new ArrayList<>();
        positionInterestIds = new ArrayList<>();
        searchStrategies = new ArrayList<>();

        searchStrategies.add("Exact"); 
    	searchStrategies.add("Approximate");
    }

    public String getPreferredLocation() {
        return preferredLocation;
    }

    public void setPreferredLocation(String preferredLocation) {
        this.preferredLocation = preferredLocation;
    }

    public List<Integer> getStudentSkillIds() {
        return studentSkillIds;
    }

    public void setStudentSkills(List<Integer> studentSkillIds) {
        this.studentSkillIds = studentSkillIds;
    }

    public List<Integer> getStudentInterestIds() {
        return studentInterestIds;
    }

    public void setStudentInterestIds(List<Integer> studentInterestIds) {
        this.studentInterestIds = studentInterestIds;
    }

    public List<Integer> getPositionInterestIds() {
        return positionInterestIds;
    }

    public void setPositionInterestIds(List<Integer> positionInterestIds) {
        this.positionInterestIds = positionInterestIds;
    }

    public List<String> getSearchStrategies() {
		return searchStrategies;
	}

	public void setSearchStrategies(List<String> searchStrategies) {
		this.searchStrategies = searchStrategies;
	}

    public String getSelectedStrategy() {
		return selectedStrategy;
	}

	public void setSelectedStrategy(String selectedStrategy) {
		this.selectedStrategy = selectedStrategy;
	}
}
