package services;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import myy803.traineeshipmanagement.domainmodel.Logbook;
import myy803.traineeshipmanagement.domainmodel.LogbookEntry;
import myy803.traineeshipmanagement.domainmodel.Position;
import myy803.traineeshipmanagement.dto.LogbookDto;
import myy803.traineeshipmanagement.mappers.LogbookMapper;
import myy803.traineeshipmanagement.mappers.PositionMapper;
import myy803.traineeshipmanagement.services.impl.LogbookServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.util.ReflectionTestUtils;

@SpringBootTest
@ContextConfiguration(classes = {LogbookServiceImpl.class})
class LogbookServiceTest {

    @MockBean
    private LogbookMapper logbookMapper;
    @MockBean
    private PositionMapper positionMapper;

    private LogbookServiceImpl logbookService;

    private Logbook logbook;
    private Position position;

    @BeforeEach
    void setUp() {
        logbookService = new LogbookServiceImpl();
        logbookService.getClass(); 

        logbookService = new LogbookServiceImpl();
        ReflectionTestUtils.setField(logbookService, "logbookMapper", logbookMapper);
        ReflectionTestUtils.setField(logbookService, "positionMapper", positionMapper);

        logbook = new Logbook();
        logbook.setLogbookId(1);
        logbook.setPositionId(10);

        position = new Position();
        position.setPositionId(10);
        position.setTraineeUsername("student1");
    }

    @Test
    void addNewEntry_shouldAddEntryAndSaveLogbook() {
        when(logbookMapper.findByPositionId(10)).thenReturn(Optional.of(logbook));

        LocalDate entryDate = LocalDate.of(2025, 1, 1);
        logbookService.addNewEntry(10, "Test Entry", entryDate);

        assertEquals(1, logbook.getEntries().size());
        LogbookEntry entry = logbook.getEntries().get(0);
        assertEquals("Test Entry", entry.getDescription());
        assertEquals(entryDate, entry.getEntryDate());
        assertEquals(logbook.getLogbookId(), entry.getLogbookId());

        verify(logbookMapper).save(logbook);
    }

    @Test
    void addNewEntry_shouldThrowExceptionIfLogbookNotFound() {
        when(logbookMapper.findByPositionId(999)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            logbookService.addNewEntry(999, "Entry", LocalDate.now());
        });

        assertEquals("Logbook not found", exception.getMessage());
    }

    @Test
    void getStudentLogbook_shouldReturnLogbookDtoFromPosition() {
        when(positionMapper.findByTraineeUsername("student1")).thenReturn(Optional.of(position));
        when(logbookMapper.findByPositionId(10)).thenReturn(Optional.of(logbook));

        logbook.addEntry(new LogbookEntry(LocalDate.of(2025, 5, 5), "Test Entry"));

        LogbookDto dto = logbookService.getStudentLogbook("student1");

        assertEquals(1, dto.getLogbookId());
        assertEquals(10, dto.getPositionId());
        assertEquals(List.of("Test Entry"), dto.getEntryDescriptions());
        assertEquals(List.of(LocalDate.of(2025, 5, 5)), dto.getEntryDates());
    }

    @Test
    void getStudentLogbook_shouldThrowIfNoPosition() {
        when(positionMapper.findByTraineeUsername("unknown")).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            logbookService.getStudentLogbook("unknown");
        });

        assertEquals("Position not found", ex.getMessage());
    }

    @Test
    void getPositionLogbook_shouldReturnExistingDto() {
        logbook.addEntry(new LogbookEntry(LocalDate.of(2025, 4, 4), "Reviewed documents"));
        when(logbookMapper.findByPositionId(10)).thenReturn(Optional.of(logbook));

        LogbookDto dto = logbookService.getPositionLogbook(10);

        assertEquals(1, dto.getLogbookId());
        assertEquals(10, dto.getPositionId());
        assertEquals(List.of("Reviewed documents"), dto.getEntryDescriptions());
        assertEquals(List.of(LocalDate.of(2025, 4, 4)), dto.getEntryDates());
    }

    @Test
    void getPositionLogbook_shouldCreateNewIfMissing() {
        when(logbookMapper.findByPositionId(999)).thenReturn(Optional.empty());

        LogbookDto dto = logbookService.getPositionLogbook(999);

        assertEquals(0, dto.getLogbookId()); 
        assertEquals(999, dto.getPositionId());
        assertTrue(dto.getEntryDescriptions().isEmpty());
        assertTrue(dto.getEntryDates().isEmpty());

        verify(logbookMapper).save(any(Logbook.class));
    }

    @Test
    void doesEntryDateExist_shouldReturnTrueWhenDateExists() {
        LocalDate existingDate = LocalDate.of(2025, 5, 5);
        when(logbookMapper.existsByEntries_EntryDate(existingDate)).thenReturn(true);

        boolean result = logbookService.doesEntryDateExist(existingDate);

        assertTrue(result);
        verify(logbookMapper).existsByEntries_EntryDate(existingDate);
    }

    @Test
    void doesEntryDateExist_shouldReturnFalseWhenDateDoesNotExist() {
        LocalDate nonExistingDate = LocalDate.of(2025, 5, 5);
        when(logbookMapper.existsByEntries_EntryDate(nonExistingDate)).thenReturn(false);

        boolean result = logbookService.doesEntryDateExist(nonExistingDate);

        assertFalse(result);
        verify(logbookMapper).existsByEntries_EntryDate(nonExistingDate);
    }
}
