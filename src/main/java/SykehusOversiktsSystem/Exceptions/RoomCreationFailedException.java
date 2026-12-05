package SykehusOversiktsSystem.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST, reason = "Create room failed")
public class RoomCreationFailedException extends RuntimeException {

    public RoomCreationFailedException() {
        super("New room must contain: roomNumber, patientCapacity ");
    }
}
