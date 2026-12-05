package SykehusOversiktsSystem.Modules.Objects;

import java.time.LocalDateTime;

public class MedicalJournalEntry {
    private Long id;
    private LocalDateTime dateTime;
    private String description;
    private String notes;

    public MedicalJournalEntry(Long id, LocalDateTime dateTime, String description, String notes) {
        this.id = id;
        this.dateTime = dateTime;
        this.description = description;
        this.notes = notes;
    }
}
