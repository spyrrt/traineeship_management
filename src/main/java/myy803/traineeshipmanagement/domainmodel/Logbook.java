package myy803.traineeshipmanagement.domainmodel;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import myy803.traineeshipmanagement.dto.LogbookDto;

@Entity
@Table(name="logbooks")
public class Logbook {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="logbook_id")
    private int logbookId;

    @Column(name="position_id")
    private int positionId;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "logbook_id") 
    private List<LogbookEntry> entries;

    public Logbook() {
        entries = new ArrayList<>();
    }

    public Logbook(int positionId) {
        this.positionId = positionId;
    }

    public LogbookDto buildLogbookDto() {
        List<String> descriptions = new ArrayList<>();
        List<LocalDate> dates = new ArrayList<>();
        
        for (LogbookEntry entry : entries) {
            descriptions.add(entry.getDescription());
            dates.add(entry.getEntryDate());
        }
            
        return new LogbookDto(logbookId, positionId, descriptions, dates);
    }

	public int getLogbookId() {
        return logbookId;
    }

    public void setLogbookId(int logbookId) {
        this.logbookId = logbookId;
    } 

    public int getPositionId() {
        return positionId;
    }

    public void setPositionId(int positionId) {
        this.positionId = positionId;
    }


    public List<LogbookEntry> getEntries() {
        return entries;
    }

    public void addEntry(LogbookEntry entry) {
        entries.add(entry);
        entry.setLogbookId(logbookId);
    }

    public void removeEntry(LogbookEntry entry) {
        entries.remove(entry);
        entry.setLogbookId(-1);
    }
}
