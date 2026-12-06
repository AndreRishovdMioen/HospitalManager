package SykehusOversiktsSystem.Modules.DTO.ResponseDTO;

import java.util.List;

public record BuildingResponseDTO(
        Long id,
        String name,
        List<FloorResponseDTO> floorList
) {
}
