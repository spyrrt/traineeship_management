package myy803.traineeshipmanagement.domainmodel;

import java.util.ArrayList;
import java.util.List;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import myy803.traineeshipmanagement.dto.StudentDto;

@Entity
@Table(name="students")
public class Student {
    @Id 
    @Column(name="username")
    private String username;

    @Column(name="full_name")
    private String fullName;

    @Column(name="am")
    private int am;

    @Column(name="avg_grade")
    @Min(value = 0, message = "Average grade must be between 0 and 10.")
    @Max(value = 10, message = "Average grade must be between 0 and 10.")
    private double avgGrade;

    @Column(name="location")
    private String location;

    @Column(name="looking_for_training")
    private boolean lookingForTraining;

    @ManyToMany(fetch = FetchType.EAGER,
			cascade = {CascadeType.PERSIST,CascadeType.MERGE,CascadeType.REFRESH,CascadeType.REMOVE})
	@JoinTable(
			name = "student_skills",
			joinColumns = @JoinColumn(
					name = "username", referencedColumnName = "username"
			),
			inverseJoinColumns = @JoinColumn(
					name = "skill_id", referencedColumnName = "skill_id"
			)
	)
	private List<Skill> studentSkills;

    @ManyToMany(fetch = FetchType.EAGER,
			cascade = {CascadeType.PERSIST,CascadeType.MERGE,CascadeType.REFRESH,CascadeType.REMOVE})
	@JoinTable(
			name = "student_interests",
			joinColumns = @JoinColumn(
					name = "username", referencedColumnName = "username"
			),
			inverseJoinColumns = @JoinColumn(
					name = "interest_id", referencedColumnName = "interest_id"
			)
	)
	private List<Interest> studentInterests;

    public Student() {
        studentSkills = new ArrayList<>();
        studentInterests = new ArrayList<>();
    }

    public Student(String username, String fullName, int am, String location,
					   List<Skill> studentSkills,
					   List<Interest> studentInterests) {
		this.username = username;
		this.fullName = fullName;
		this.am = am;
        this.location = location;
		this.studentSkills = studentSkills;
		this.studentInterests = studentInterests;
	}

    public StudentDto buildStudentDto() {
        StudentDto studentDto = new StudentDto(username, fullName, am, avgGrade, location, lookingForTraining);
        studentDto.setStudentInterests(studentInterests);
        studentDto.setStudentSkills(studentSkills);
        return studentDto;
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

    public int getAm() {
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

    public List<Skill> getStudentSkills() {
        return studentSkills;
    }

    public void setStudentSkills(List<Skill> skills) {
        if (skills == null) {
            this.studentSkills = new ArrayList<>();
        } else {
            this.studentSkills = new ArrayList<>(skills);
        }
    }

    public List<Interest> getStudentInterests() {
        return studentInterests;
    }

    public void setStudentInterests(List<Interest> interests) {
        if (interests == null) {
            this.studentInterests = new ArrayList<>();
        } else {
            this.studentInterests = new ArrayList<>(interests);
        }
    }

    public void clear() {
        studentInterests.removeAll(studentInterests);
        studentSkills.removeAll(studentSkills);
    }
}
