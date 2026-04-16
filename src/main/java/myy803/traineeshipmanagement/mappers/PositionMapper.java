package myy803.traineeshipmanagement.mappers;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import myy803.traineeshipmanagement.domainmodel.Position;

public interface PositionMapper extends JpaRepository<Position, Integer> {
    List<Position> findByCompanyUsernameAndTraineeUsernameIsNotNull(String companyUsername);
    List<Position> findByTraineeUsernameIsNull();
    List<Position> findByPositionSkills_SkillIdIn(List<Integer> skillIds);
    List<Position> findByCompanyUsernameIsNotNullAndTraineeUsernameIsNotNullAndSupervisorUsernameIsNotNull();
    List<Position> findBySupervisorUsername(String username);
    Optional<Position> findByTraineeUsername(String username);
    List<Position> findAllByTraineeUsername(String username);
} 
