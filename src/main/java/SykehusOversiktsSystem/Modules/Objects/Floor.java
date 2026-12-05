package SykehusOversiktsSystem.Modules.Objects;

import java.util.List;

public class Floor {
    private Long id;
    private Long floorNumber;

    private Building building;
    private Employee floorManager;
    private List<Employee> floorEmployeeList;
    private List<Room> roomList;

    public Floor(Long id, Long floorNumber, Building building, Employee floorManager, List<Employee> floorEmployeeList, List<Room> roomList) {
        this.id = id;
        this.floorNumber = floorNumber;
        this.building = building;
        this.floorManager = floorManager;
        this.floorEmployeeList = floorEmployeeList;
        this.roomList = roomList;
    }
}
