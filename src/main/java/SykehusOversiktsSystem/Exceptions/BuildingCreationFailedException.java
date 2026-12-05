package SykehusOversiktsSystem.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST, reason = "Create building failed")
public class BuildingCreationFailedException extends RuntimeException {
    public BuildingCreationFailedException() {
        super("New building must contain name");
    }
}
