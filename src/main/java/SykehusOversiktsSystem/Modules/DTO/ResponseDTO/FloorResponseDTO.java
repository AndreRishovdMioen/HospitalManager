package SykehusOversiktsSystem.Modules.DTO.ResponseDTO;

import java.util.List;

public record FloorResponseDTO(
        Long floorId,
        Long floorNumber,
        Long buildingId,
        List<RoomResponseDTO> roomList
) {
}
