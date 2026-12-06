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
@Table(name = "room")
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "room_id")
    private Long roomId;
    private Long roomNumber;
    private Long patientCapacity = 0L; // Default 0

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "floor_id", nullable = false)
    private Floor floor;

    @Enumerated(EnumType.STRING)
    private RoomType roomType;

    @Transient
    private List<Patient> patientList; // Can be null

    @Transient
    private List<Employee> employeeList; // Can be null

    /*
    public Room(Long roomId, Long roomNumber, Long patientCapacity, Floor floor, RoomType roomType, List<Patient> patientList, List<Employee> employeeList) {
        this.roomId = roomId;
        this.roomNumber = roomNumber;
        this.patientCapacity = patientCapacity;
        this.floor = floor;
        this.roomType = roomType;
        this.patientList = patientList;
        this.employeeList = employeeList;
    }

     */
}
