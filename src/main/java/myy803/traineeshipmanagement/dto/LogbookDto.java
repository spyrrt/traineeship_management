package myy803.traineeshipmanagement.dto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import myy803.traineeshipmanagement.domainmodel.Logbook;
import myy803.traineeshipmanagement.domainmodel.LogbookEntry;

public class LogbookDto {
    private int logbookId;
    private int positionId;
    private List<String> entryDescriptions;
    private List<LocalDate> entryDates;

    public LogbookDto() {
        entryDescriptions = new ArrayList<>();
        entryDates = new ArrayList<>(); 
    }

    public LogbookDto(int logbookId, int positionId,
                        List<String> entryDescriptions, List<LocalDate> entryDates) {
        this.logbookId = logbookId;
        this.positionId = positionId;
        this.entryDescriptions = entryDescriptions;
        this.entryDates = entryDates;
    }

    public Logbook buildLogbook() {
        Logbook logbook = new Logbook();
        logbook.setLogbookId(logbookId);
        logbook.setPositionId(positionId);

        for (int i = 0; i < entryDescriptions.size(); i++) {
            String description = entryDescriptions.get(i);
            LocalDate date = entryDates.get(i);
            logbook.addEntry(new LogbookEntry(date, description));
        }

        return logbook;
    }

    public int getLogbookId() {
        return logbookId;
    }

    public int getPositionId() {
        return positionId;
    }

    public void setPositionId(int positionId) {
        this.positionId = positionId;
    }

    public List<String> getEntryDescriptions() { 
        return entryDescriptions; 
    }

    public void setEntryDescriptions(List<String> entryDescriptions) { 
        this.entryDescriptions = entryDescriptions != null ? 
            new ArrayList<>(entryDescriptions) : new ArrayList<>();
    }
    
    public List<LocalDate> getEntryDates() { 
        return entryDates; 
    }

    public void setEntryDates(List<LocalDate> entryDates) {
        this.entryDates = entryDates != null ?
            new ArrayList<>(entryDates) : new ArrayList<>();
    }

    public void addEntry(String description, LocalDate date) {
        this.entryDescriptions.add(description);
        this.entryDates.add(date);
    }
}