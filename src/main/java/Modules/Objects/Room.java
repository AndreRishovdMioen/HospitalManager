package Modules.Objects;

import Modules.Enums.RoomType;

import java.util.List;

public class Room {
    private Long id;
    private Long roomNumber;
    private Long patientCapacity; // Can be null

    private Floor floor;
    private RoomType roomType;

    private List<Patient> patientList; // Can be null
    private List<Employee> employeeList; // Can be null

    public Room(Long id, Long roomNumber, Long patientCapacity, Floor floor, RoomType roomType, List<Patient> patientList, List<Employee> employeeList) {
        this.id = id;
        this.roomNumber = roomNumber;
        this.patientCapacity = patientCapacity;
        this.floor = floor;
        this.roomType = roomType;
        this.patientList = patientList;
        this.employeeList = employeeList;
    }
}
