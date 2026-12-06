package SykehusOversiktsSystem.Modules.DTO.ResponseDTO;

import SykehusOversiktsSystem.Modules.Enums.RoomType;

public record RoomResponseDTO(
        Long roomId,
        Long roomNumber,
        Long patientCapacity,
        Long floorId,
        RoomType roomType
) {
}
