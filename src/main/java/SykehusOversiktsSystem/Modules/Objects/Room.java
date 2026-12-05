package SykehusOversiktsSystem.Modules.Objects;

import SykehusOversiktsSystem.Modules.Enums.RoomType;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "room_id")
    private Long id;
    private Long roomNumber;
    private Long patientCapacity; // Default 0

    private Floor floor;
    private RoomType roomType;

    private List<Patient> patientList; // Can be null
    private List<Employee> employeeList; // Can be null

    /*
    public Room(Long id, Long roomNumber, Long patientCapacity, Floor floor, RoomType roomType, List<Patient> patientList, List<Employee> employeeList) {
        this.id = id;
        this.roomNumber = roomNumber;
        this.patientCapacity = patientCapacity;
        this.floor = floor;
        this.roomType = roomType;
        this.patientList = patientList;
        this.employeeList = employeeList;
    }

     */
}
