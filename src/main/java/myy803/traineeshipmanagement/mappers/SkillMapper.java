package myy803.traineeshipmanagement.mappers;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import myy803.traineeshipmanagement.domainmodel.Skill;

public interface SkillMapper extends JpaRepository<Skill, String> {
	Optional<Skill> findByName(String name);
}

