package SykehusOversiktsSystem.Modules.Objects;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "floor")
public class Floor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "floor_id")
    private Long floorId;
    private Long floorNumber;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "building_id", nullable = false)
    private Building building;

    @Transient
    private Employee floorManager;
    @Transient
    private List<Employee> floorEmployeeList = new ArrayList<>();

    @OneToMany(mappedBy = "floor", cascade = CascadeType.REMOVE)
    private List<Room> roomList = new ArrayList<>();
}
