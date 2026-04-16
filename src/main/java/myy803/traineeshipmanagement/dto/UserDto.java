package myy803.traineeshipmanagement.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import myy803.traineeshipmanagement.domainmodel.User;
import myy803.traineeshipmanagement.utils.Role;

public class UserDto {

    @NotBlank(message = "Username cannot be empty.")
    @Size(min = 4, max = 250)
    private String username;

    @NotBlank(message = "Password cannot be empty.")
    @Size(min = 4, max = 250)
    private String password;

    private Role role;

    public UserDto(String username, String password, Role role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public User toUser(BCryptPasswordEncoder passwordEncoder) {
        User user = new User();
        user.setUsername(this.username);
        user.setPassword(passwordEncoder.encode(this.password));
        user.setRole(this.role);
        return user;
    }

    @Override
    public String toString() {
        return "UserDto [username=" + username + ", role=" + role + "]";
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
