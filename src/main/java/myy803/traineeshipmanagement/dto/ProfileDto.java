package myy803.traineeshipmanagement.dto;

public abstract class ProfileDto {

    private String username;
    private String fullName;

    public ProfileDto() {}

    public ProfileDto(String username, String fullName) {
        this.username = username;
        this.fullName = fullName;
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
