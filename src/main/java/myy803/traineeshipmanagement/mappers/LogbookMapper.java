package myy803.traineeshipmanagement.mappers;

import myy803.traineeshipmanagement.domainmodel.Logbook;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LogbookMapper extends JpaRepository<Logbook, Integer> {
    Optional<Logbook> findByPositionId(Integer positionId);
    boolean existsByEntries_EntryDate(LocalDate entryDate);
}