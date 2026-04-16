package myy803.traineeshipmanagement.domainmodel;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import myy803.traineeshipmanagement.dto.ProfessorDto;

@Entity
@Table(name="professors")
public class Professor {
    @Id 
    @Column(name="username")
    private String username;

    @Column(name="full_name")
    private String fullName;

    @ManyToMany(fetch = FetchType.EAGER,
			cascade = {CascadeType.PERSIST,CascadeType.MERGE,CascadeType.REFRESH,CascadeType.REMOVE})
	@JoinTable(
			name = "professor_interests",
			joinColumns = @JoinColumn(
					name = "username", referencedColumnName = "username"
			),
			inverseJoinColumns = @JoinColumn(
					name = "interest_id", referencedColumnName = "interest_id"
			)
	)
	private List<Interest> professorInterests;

    @OneToMany(fetch = FetchType.EAGER,
            cascade = {CascadeType.PERSIST,CascadeType.MERGE,CascadeType.REFRESH,CascadeType.REMOVE})
    @JoinColumn(name = "supervisor_username", referencedColumnName = "username")
    private List<Position> supervisedPositions = new ArrayList<>();

    public Professor() {
        professorInterests = new ArrayList<>();
    }

    public Professor(String username, String fullName, 
                        List<Interest> professorInterests) {
        this.username = username;
        this.fullName = fullName;
        this.professorInterests = professorInterests;
    }

    public ProfessorDto buildProfessorDto() {
        ProfessorDto professorDto = new ProfessorDto(username, fullName);
        professorDto.setProfessorInterests(professorInterests);
        return professorDto;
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

    public List<Interest> getProfessorInterests() {
        return professorInterests;
    }

    public void setProfessorInterests(List<Interest> interests) {
        if (interests == null) {
            this.professorInterests = new ArrayList<>();
        } else {
            this.professorInterests = new ArrayList<>(interests);
        }
    }

    public void clear() {
        professorInterests.removeAll(professorInterests);
    }

    public int getCurrentLoad() {
        return supervisedPositions.size();
    }

    public void assign(Position position) {
        if (!supervisedPositions.contains(position)) {
            supervisedPositions.add(position);
            position.setSupervisorUsername(this.username);
        }
    }

    public void unassign(Position position) {
        if (supervisedPositions.contains(position)) {
            supervisedPositions.remove(position);
            position.setSupervisorUsername(null);
        }
    }
}
