package SykehusOversiktsSystem.Tools;

import SykehusOversiktsSystem.Modules.DTO.BuildingDTO;
import SykehusOversiktsSystem.Modules.DTO.FloorDTO;
import SykehusOversiktsSystem.Modules.DTO.ResponseDTO.BuildingResponseDTO;
import SykehusOversiktsSystem.Modules.DTO.ResponseDTO.FloorResponseDTO;
import SykehusOversiktsSystem.Modules.DTO.ResponseDTO.RoomResponseDTO;
import SykehusOversiktsSystem.Modules.DTO.RoomDTO;
import SykehusOversiktsSystem.Modules.Enums.RoomType;
import SykehusOversiktsSystem.Service.BuildingService;
import SykehusOversiktsSystem.Service.FloorService;
import SykehusOversiktsSystem.Service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class TestData {
    //Test data
    private final BuildingService buildingService;
    private final FloorService floorService;
    private final RoomService roomService;

    public void generateTestData() {
        List<Long> tempList = new ArrayList<>();
        // Buildings
        BuildingResponseDTO buildingResponseDTO1 = buildingService.createNewBuilding(
                new BuildingDTO(0L, "A", tempList)
        );
        BuildingResponseDTO buildingResponseDTO2 = buildingService.createNewBuilding(
                new BuildingDTO(0L, "B", tempList)
        );
        BuildingResponseDTO buildingResponseDTO3 = buildingService.createNewBuilding(
                new BuildingDTO(0L, "C", tempList)
        );

        // Floors
        FloorResponseDTO floorResponseDTO1 = floorService.createNewFloor(
                new FloorDTO(0L, 1L, buildingResponseDTO1.buildingId(), 0L, tempList)
        );
        FloorResponseDTO floorResponseDTO2 = floorService.createNewFloor(
                new FloorDTO(0L, 2L, buildingResponseDTO1.buildingId(), 0L, tempList)
        );
        FloorResponseDTO floorResponseDTO3 = floorService.createNewFloor(
                new FloorDTO(0L, 3L, buildingResponseDTO1.buildingId(), 0L, tempList)
        );
        FloorResponseDTO floorResponseDTO4 = floorService.createNewFloor(
                new FloorDTO(0L, 1L, buildingResponseDTO2.buildingId(), 0L, tempList)
        );
        FloorResponseDTO floorResponseDTO5 = floorService.createNewFloor(
                new FloorDTO(0L, 2L, buildingResponseDTO2.buildingId(), 0L, tempList)
        );
        FloorResponseDTO floorResponseDTO6 = floorService.createNewFloor(
                new FloorDTO(0L, 1L, buildingResponseDTO3.buildingId(), 0L, tempList)
        );

        // Rooms
        RoomResponseDTO roomResponseDTO1 = roomService.createNewRoom(
                new RoomDTO(0L, 101L, 0L, RoomType.RECEPTION, floorResponseDTO1.floorId())
        );
        RoomResponseDTO roomResponseDTO2 = roomService.createNewRoom(
                new RoomDTO(0L, 102L, 0L, RoomType.CORRIDOR, floorResponseDTO1.floorId())
        );
        RoomResponseDTO roomResponseDTO3 = roomService.createNewRoom(
                new RoomDTO(0L, 103L, 0L, RoomType.WAITING, floorResponseDTO1.floorId())
        );
        RoomResponseDTO roomResponseDTO4 = roomService.createNewRoom(
                new RoomDTO(0L, 104L, 0L, RoomType.STORAGE, floorResponseDTO1.floorId())
        );
        RoomResponseDTO roomResponseDTO5 = roomService.createNewRoom(
                new RoomDTO(0L, 201L, 1L, RoomType.PATIENT_ROOM, floorResponseDTO2.floorId())
        );
        RoomResponseDTO roomResponseDTO6 = roomService.createNewRoom(
                new RoomDTO(0L, 301L, 0L, RoomType.BUILDING_ADMIN, floorResponseDTO3.floorId())
        );
        RoomResponseDTO roomResponseDTO7 = roomService.createNewRoom(
                new RoomDTO(0L, 101L, 1L, RoomType.DOCTORS_OFFICE, floorResponseDTO4.floorId())
        );
        RoomResponseDTO roomResponseDTO8 = roomService.createNewRoom(
                new RoomDTO(0L, 102L, 2L, RoomType.PATIENT_ROOM, floorResponseDTO4.floorId())
        );
        RoomResponseDTO roomResponseDTO9 = roomService.createNewRoom(
                new RoomDTO(0L, 201L, 1L, RoomType.PATIENT_ROOM, floorResponseDTO5.floorId())
        );
        RoomResponseDTO roomResponseDTO10 = roomService.createNewRoom(
                new RoomDTO(0L, 202L, 1L, RoomType.SURGICAL, floorResponseDTO5.floorId())
        );
        RoomResponseDTO roomResponseDTO11 = roomService.createNewRoom(
                new RoomDTO(0L, 101L, 0L, RoomType.OFFICE, floorResponseDTO6.floorId())
        );
    }
}
