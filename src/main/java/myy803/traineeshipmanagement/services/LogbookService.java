package myy803.traineeshipmanagement.services;

import java.time.LocalDate;

import myy803.traineeshipmanagement.dto.LogbookDto;

public interface LogbookService {
    void addNewEntry(int positionId, String description, LocalDate entryDate);
    LogbookDto getPositionLogbook(int positionId);
    LogbookDto getStudentLogbook(String username);
    boolean doesEntryDateExist(LocalDate entryDate);
}
