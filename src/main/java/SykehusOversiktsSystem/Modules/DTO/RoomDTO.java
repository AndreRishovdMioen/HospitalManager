package SykehusOversiktsSystem.Modules.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record RoomDTO(
        Long id,

        @NotNull(message = "Room number is required")
        @Positive(message = "Room number must be positive")
        Long roomNumber,

        @NotNull(message = "Patient capacity is required")
        @Positive(message = "Patient capacity must be positive")
        Long patientCapacity
) {
}
