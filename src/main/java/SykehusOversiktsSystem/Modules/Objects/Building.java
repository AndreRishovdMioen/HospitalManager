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
@Table(name = "building")
public class Building {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "building_id")
    private Long buildingId;
    private String name;

    @Builder.Default
    @OneToMany(mappedBy = "building", cascade = CascadeType.REMOVE)
    private List<Floor> floorList = new ArrayList<>();
}
