package SykehusOversiktsSystem.Modules.DTO.ResponseDTO;

import SykehusOversiktsSystem.Modules.Enums.RoomType;

public record RoomResponseDTO(
        Long id,
        Long roomNumber,
        Long patientCapacity,
        Long floorId,
        Long floorNumber,
        RoomType roomType
) {
}
