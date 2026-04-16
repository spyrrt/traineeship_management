package myy803.traineeshipmanagement.domainmodel;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import myy803.traineeshipmanagement.dto.CompanyDto;
import myy803.traineeshipmanagement.dto.PositionDto;

@Entity
@Table(name="companies")
public class Company {

    @Id 
    @Column(name="username")
    private String username;

    @Column(name="company_name")
    private String companyName;

    @Column(name="location")
    private String location;

    @OneToMany(
            mappedBy = "company", 
            cascade = CascadeType.ALL, 
            orphanRemoval = true
    )
    private List<Position> positions = new ArrayList<>();

    public Company() {}

    public Company(String username, String companyName, String location) {
        this.username = username;
        this.companyName = companyName;
        this.location = location;
    }

    public CompanyDto buildCompanyDto() {
        return new CompanyDto(username, companyName, location);
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public List<Position> getPositions() {
        return positions;
    }

    public void setPositions(List<Position> positions) {
        this.positions = positions;
    }

    public void addPosition(Position position) {
        positions.add(position);
        position.setCompany(this);
    }

    public void removePosition(Position position) {
        positions.remove(position);
        position.setCompany(null);
    }

    public List<PositionDto> buildPositionDtos() {
        ArrayList<PositionDto> positionDtos = new ArrayList<>();

        for(Position position : positions) {
            positionDtos.add(position.builPositionDto());
        }

        return positionDtos;
    }
}
