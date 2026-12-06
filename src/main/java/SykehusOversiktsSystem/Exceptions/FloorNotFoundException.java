package SykehusOversiktsSystem.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND, reason = "Floor not found")
public class FloorNotFoundException extends RuntimeException{
    public FloorNotFoundException(Long floorId) {
        super("Floor with roomId: " + floorId + " was not found");
    }
}
