package SykehusOversiktsSystem.Modules.DTO;

import jakarta.validation.constraints.NotNull;

import java.util.List;

public record BuildingDTO(
        Long buildingId,

        @NotNull(message = "Building must have a name")
        String name,

        List<Long> floorIdList
) {

}
