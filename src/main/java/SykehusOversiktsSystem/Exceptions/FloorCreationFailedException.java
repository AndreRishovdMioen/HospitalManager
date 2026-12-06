package SykehusOversiktsSystem.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST, reason = "Create floor failed")
public class FloorCreationFailedException extends RuntimeException{
    public FloorCreationFailedException() {
        super("New floor must contain floor number, building roomId");
    }
}
