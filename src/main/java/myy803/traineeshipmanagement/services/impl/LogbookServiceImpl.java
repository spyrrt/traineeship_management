package myy803.traineeshipmanagement.services.impl;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import myy803.traineeshipmanagement.domainmodel.Logbook;
import myy803.traineeshipmanagement.domainmodel.LogbookEntry;
import myy803.traineeshipmanagement.domainmodel.Position;
import myy803.traineeshipmanagement.dto.LogbookDto;
import myy803.traineeshipmanagement.mappers.LogbookMapper;
import myy803.traineeshipmanagement.mappers.PositionMapper;
import myy803.traineeshipmanagement.services.LogbookService;

@Service
public class LogbookServiceImpl implements LogbookService{

    @Autowired
    private LogbookMapper logbookMapper;
    @Autowired
    private PositionMapper positionMapper;

    @Override
    public void addNewEntry(int positionId, String description, LocalDate entryDate) {
        Optional<Logbook> optLogbook = logbookMapper.findByPositionId(positionId);
        Logbook logbook = optLogbook.orElseThrow(() -> new RuntimeException("Logbook not found"));
        
        LogbookEntry entry = new LogbookEntry(entryDate, description);
        logbook.addEntry(entry);
        entry.setLogbookId(logbook.getLogbookId());
        logbookMapper.save(logbook);
    }

    @Override
    public LogbookDto getStudentLogbook(String username) {
        Optional<Position> optPosition = positionMapper.findByTraineeUsername(username);
        Position position = optPosition.orElseThrow(() -> new RuntimeException("Position not found"));

        return getPositionLogbook(position.getPositionId());
    }

    @Override
    public LogbookDto getPositionLogbook(int positionId) {
    	Optional<Logbook> optLogbook = logbookMapper.findByPositionId(positionId);
        
        if (optLogbook.isEmpty()) {
            Logbook newLogbook = new Logbook();
            newLogbook.setPositionId(positionId);
            logbookMapper.save(newLogbook);
            return newLogbook.buildLogbookDto();
        }
        
        Logbook logbook = optLogbook.get();
        return logbook.buildLogbookDto();
    }

    @Override
    public boolean doesEntryDateExist(LocalDate entryDate) {
        return logbookMapper.existsByEntries_EntryDate(entryDate);
    }
    
}
