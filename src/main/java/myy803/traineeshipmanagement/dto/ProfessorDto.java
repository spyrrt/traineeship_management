package myy803.traineeshipmanagement.dto;

import java.util.ArrayList;
import java.util.List;

import myy803.traineeshipmanagement.domainmodel.Interest;
import myy803.traineeshipmanagement.domainmodel.Professor;

public class ProfessorDto extends ProfileDto{
    
    private List<Interest> professorInterests;

    public ProfessorDto() {
        super();
        this.professorInterests = new ArrayList<>();
    }

    public ProfessorDto(String username, String fullName) {
        super(username, fullName);
        this.professorInterests = new ArrayList<>();
    }

    public void buildProfessorProfile(Professor professor) {
        professor.clear();

        professor.setUsername(getUsername());
        professor.setFullName(getFullName());
        professor.setProfessorInterests(professorInterests);

        this.toString();
    }

    @Override
    public String toString() {
        return "StudentDto [username=" + getUsername() + ", fullName=" + getFullName() + 
                ", professorInterests=(" + formatList(professorInterests) + ")]";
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

    public List<Interest> getProfessorInterests() {
        return professorInterests;
    }

    public void setProfessorInterests(List<Interest> professorInterests) {
        this.professorInterests = professorInterests;
    }
}
