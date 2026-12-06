package SykehusOversiktsSystem.Modules.DTO.ResponseDTO;

import java.util.List;

public record BuildingResponseDTO(
        Long buildingId,
        String buildingName,
        List<FloorResponseDTO> floorList
) {
}
