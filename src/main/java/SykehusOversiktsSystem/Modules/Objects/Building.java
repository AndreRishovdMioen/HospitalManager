package SykehusOversiktsSystem.Modules.Objects;

import java.util.List;

public class Building {
    private Long id;
    private String name;

    private List<Floor> floorList;

    public Building(Long id, String name, List<Floor> floorList) {
        this.id = id;
        this.name = name;
        this.floorList = floorList;
    }
}
