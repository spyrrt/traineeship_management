package myy803.traineeshipmanagement.dto;

import myy803.traineeshipmanagement.domainmodel.Company;

public class CompanyDto extends ProfileDto{
    
    private String location;

    public CompanyDto() {
        super();
    }

    public CompanyDto(String username, String fullName, String location) {
        super(username, fullName);
        this.location = location;
    }

    public void buildCompanyProfile(Company company) {
        company.setUsername(getUsername());
        company.setCompanyName(getFullName());
        company.setLocation(location);

        this.toString();
    }

    @Override
    public String toString() {
        return "CompanyDto [username=" + getUsername() + ", fullName=" + getFullName() 
            + ", location=" + location + "]";
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
