package myy803.traineeshipmanagement.services;

import org.springframework.security.core.userdetails.UserDetailsService;

import myy803.traineeshipmanagement.domainmodel.User;
import myy803.traineeshipmanagement.dto.UserDto;

public interface UserService extends UserDetailsService {
    void saveUser(UserDto userDto);
    boolean doesUserExist(String username);
    User findByUsername(String username);
    public boolean doesCommitteeUserExist();
}
