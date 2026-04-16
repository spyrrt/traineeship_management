package myy803.traineeshipmanagement.dto;

import java.util.ArrayList;
import java.util.List;

import myy803.traineeshipmanagement.domainmodel.Interest;
import myy803.traineeshipmanagement.domainmodel.Skill;
import myy803.traineeshipmanagement.domainmodel.Student;

public class StudentDto extends ProfileDto{

    private Integer am;
    private double avgGrade;
    private String location;
    private boolean lookingForTraining;
    private List<Interest> studentInterests;
    private List<Skill> studentSkills;

    public StudentDto() {
        super();
        this.studentInterests = new ArrayList<>();
        this.studentSkills = new ArrayList<>();
    }

    public StudentDto(String username, String fullName, int am, double avgGrade, String location, boolean lookingForTraining) {
        super(username, fullName);
        this.am = am;
        this.avgGrade = avgGrade;
        this.location = location;
        this.lookingForTraining = lookingForTraining;
        this.studentInterests = new ArrayList<>();
        this.studentSkills = new ArrayList<>();
    }

    public void buildStudentProfile(Student student) {
        student.clear();
        
        student.setUsername(getUsername());
        student.setFullName(getFullName());
        student.setAm(am);
        student.setAvgGrade(avgGrade);
        student.setLocation(location);
        student.setLookingForTraining(lookingForTraining);

        student.setStudentInterests(studentInterests);
        student.setStudentSkills(studentSkills);

        this.toString();
    }

    @Override
    public String toString() {
        return "StudentDto [username=" + getUsername() + ", fullName=" + getFullName() + ", am=" + am
                + ", avgGrade=" + avgGrade + ", location=" + location + ", lookingForTraining="
                + lookingForTraining + ", studentInterests=(" + formatList(studentInterests) + 
                "), studentSkills=(" + formatList(studentSkills) + ")]";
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

    public Integer getAm() {
        return am;
    }

    public void setAm(int am) {
        this.am = am;
    }

    public double getAvgGrade() {
        return avgGrade;
    }

    public void setAvgGrade(double avgGrade) {
        this.avgGrade = avgGrade;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public boolean isLookingForTraining() {
        return lookingForTraining;
    }

    public void setLookingForTraining(boolean lookingForTraining) {
        this.lookingForTraining = lookingForTraining;
    }

    public List<Interest> getStudentInterests() {
        return studentInterests;
    }

    public void setStudentInterests(List<Interest> studentInterests) {
        this.studentInterests = studentInterests;
    }

    public List<Skill> getStudentSkills() {
        return studentSkills;
    }

    public void setStudentSkills(List<Skill> studentSkills) {
        this.studentSkills = studentSkills;
    }
}
