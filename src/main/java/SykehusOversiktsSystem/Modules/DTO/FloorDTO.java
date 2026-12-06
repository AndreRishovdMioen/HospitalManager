package SykehusOversiktsSystem.Modules.DTO;

import jakarta.validation.constraints.NotNull;

import java.util.List;

public record FloorDTO(
        Long floorId,

        @NotNull(message = "Floor number is required")
        Long floorNumber,
        @NotNull(message = "Building ID is required")
        Long buildingId,
        Long floorManagerEmployeeId,
        List<Long> roomIdList
) {
}
