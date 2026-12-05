package SykehusOversiktsSystem.Modules.Objects;

import SykehusOversiktsSystem.Modules.AbstactClasses.Person;
import SykehusOversiktsSystem.Modules.Enums.Gender;

import java.util.List;

public class Patient extends Person {
    private Long id;

    private Employee familyDoctor;
    private List<MedicalJournalEntry> medicalJournalEntryList;
    private List<Appointment> appointmentList;

    public Patient(String firstName, String lastName, Long governmentId, Gender gender, String email, String phone,
                   Long id,
                   Employee familyDoctor,
                   List<MedicalJournalEntry> medicalJournalEntryList,
                   List<Appointment> appointmentList
    ) {
        super(firstName, lastName, governmentId, gender, email, phone);

        this.id = id;
        this.familyDoctor = familyDoctor;
        this.medicalJournalEntryList = medicalJournalEntryList;
        this.appointmentList = appointmentList;
    }
}
