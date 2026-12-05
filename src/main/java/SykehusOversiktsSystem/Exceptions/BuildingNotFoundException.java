package SykehusOversiktsSystem.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND, reason = "Building not found")
public class BuildingNotFoundException extends RuntimeException {
    public BuildingNotFoundException(Long buildingId) {
        super("Building with ID " + buildingId + " was not found");
    }
}
