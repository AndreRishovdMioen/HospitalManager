package Objects;

import Enums.RoomType;

import java.util.List;

public class Room {
    private Long id;
    private Long roomNumber;
    private Long patientCapacity; // Can be null

    private Floor floor;
    private RoomType roomType;

    private List<Patient> patientList; // Can be null
    private List<Employee> employeeList; // Can be null
}
