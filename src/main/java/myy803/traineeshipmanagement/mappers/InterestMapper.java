package myy803.traineeshipmanagement.mappers;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import myy803.traineeshipmanagement.domainmodel.Interest;

public interface InterestMapper extends JpaRepository<Interest, String> {
	Optional<Interest> findByName(String name);
}

