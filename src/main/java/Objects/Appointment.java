package Objects;

import Enums.AppointmentUrgency;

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

}
