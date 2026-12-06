package SykehusOversiktsSystem.Modules.DTO;

import SykehusOversiktsSystem.Modules.Enums.RoomType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record RoomDTO(
        Long id,

        @NotNull(message = "Room number is required")
        @Positive(message = "Room number must be positive")
        Long roomNumber,

        @NotNull(message = "Patient capacity is required")
        @Positive(message = "Patient capacity must be positive")
        Long patientCapacity,

        @NotNull(message = "Room type is required and must match a predefined room")
        RoomType roomType,

        @NotNull(message = "Room must have floor id")
        Long floorId
) {
}
