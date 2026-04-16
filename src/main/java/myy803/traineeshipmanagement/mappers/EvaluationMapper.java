package myy803.traineeshipmanagement.mappers;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import myy803.traineeshipmanagement.domainmodel.Evaluation;

public interface EvaluationMapper extends JpaRepository<Evaluation, String> {
    Optional<Evaluation> findByPositionId(int positionId);
}
