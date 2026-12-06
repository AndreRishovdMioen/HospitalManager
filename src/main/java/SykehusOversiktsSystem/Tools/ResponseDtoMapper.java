package SykehusOversiktsSystem.Tools;

import SykehusOversiktsSystem.Modules.DTO.ResponseDTO.BuildingResponseDTO;
import SykehusOversiktsSystem.Modules.DTO.ResponseDTO.FloorResponseDTO;
import SykehusOversiktsSystem.Modules.DTO.ResponseDTO.RoomResponseDTO;
import SykehusOversiktsSystem.Modules.Objects.Building;
import SykehusOversiktsSystem.Modules.Objects.Floor;
import SykehusOversiktsSystem.Modules.Objects.Room;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ResponseDtoMapper {
    public BuildingResponseDTO convertBuildingToResponseDTO(Building building) {
        List<FloorResponseDTO> floorResponseDTOList = new ArrayList<>();
        for(Floor floor : building.getFloorList()) {
            floorResponseDTOList.add(convertFloorToResponseDTO(floor));
        }
        return new BuildingResponseDTO(
                building.getBuildingId(),
                building.getName(),
                floorResponseDTOList
        );
    }

    public FloorResponseDTO convertFloorToResponseDTO(Floor floor) {
        List<RoomResponseDTO> roomResponseDTOList = new ArrayList<>();
        for(Room room : floor.getRoomList()) {
            roomResponseDTOList.add(convertRoomToResponseDTO(room));
        }
        return new FloorResponseDTO(
                floor.getFloorId(),
                floor.getFloorNumber(),
                floor.getBuilding().getBuildingId(),
                roomResponseDTOList
        );
    }

    public RoomResponseDTO convertRoomToResponseDTO(Room room) {
        return new RoomResponseDTO(
                room.getRoomId(),
                room.getRoomNumber(),
                room.getPatientCapacity(),
                room.getFloor().getFloorId(),
                room.getRoomType()
        );
    }
}
