package SykehusOversiktsSystem.Modules.Objects;

import SykehusOversiktsSystem.Modules.Enums.AppointmentUrgency;

import java.time.LocalDateTime;

public class Appointment {
    private Long id;
    private LocalDateTime dateTimeStart;
    private LocalDateTime dateTimeEnd;
    private String description;
    private String notes;

    private AppointmentUrgency appointmentUrgency;
    private Room appointmentRoom;
    private Patient patient;
    private Employee employee;

    public Appointment(Long id, LocalDateTime dateTimeStart, LocalDateTime dateTimeEnd, String description, String notes, AppointmentUrgency appointmentUrgency, Room appointmentRoom, Patient patient, Employee employee) {
        this.id = id;
        this.dateTimeStart = dateTimeStart;
        this.dateTimeEnd = dateTimeEnd;
        this.description = description;
        this.notes = notes;
        this.appointmentUrgency = appointmentUrgency;
        this.appointmentRoom = appointmentRoom;
        this.patient = patient;
        this.employee = employee;
    }
}
