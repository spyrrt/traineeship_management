package myy803.traineeshipmanagement.mappers;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import myy803.traineeshipmanagement.domainmodel.User;
import myy803.traineeshipmanagement.utils.Role;

public interface UserMapper extends JpaRepository<User, String> {
	
	Optional<User> findByUsername(String username);
    List<User> findByRole(Role role);

}
