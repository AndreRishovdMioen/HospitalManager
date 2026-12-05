package SykehusOversiktsSystem.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST, reason = "Create room failed")
public class CreateRoomFailedException extends RuntimeException {

    public CreateRoomFailedException() {
        super("New room must contain (all as String): id, roomNumber, patientCapacity ");
    }
}
