package myy803.traineeshipmanagement.domainmodel;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="logbook_entries")
public class LogbookEntry {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="entry_id")
    private int entryId;

    @Column(name="logbook_id")
    private int logbookId;

    @Column(name="entry_date", nullable = false)
    private LocalDate entryDate;

    @Column(name="description", nullable = false, columnDefinition = "TEXT")
    private String description;

    public LogbookEntry() {
    }

    public LogbookEntry(LocalDate entryDate, String description) {
        this.entryDate = entryDate;
        this.description = description;
    }
    
    public int getEntryId() {
        return entryId;
    }

    public int getLogbookId() {
        return logbookId;
    }

    public void setLogbookId(int logbookId) {
        this.logbookId = logbookId;
    } 

    public LocalDate getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
