package SykehusOversiktsSystem.Modules.DTO.ResponseDTO;

import java.util.List;

public record FloorResponseDTO(
        Long id,
        Long floorNumber,
        Long buildingId,
        String buildingName,
        List<RoomResponseDTO> roomList
) {
}
