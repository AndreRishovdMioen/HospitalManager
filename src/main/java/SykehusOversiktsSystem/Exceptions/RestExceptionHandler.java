package SykehusOversiktsSystem.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class RestExceptionHandler {

    // Room
    @ExceptionHandler(RoomNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleRoomNotFoundException() {
        return new ResponseEntity<>(ErrorResponse
                .builder()
                .errorMessage("Room not found")
                .statusCode(404)
                .timeStamp(LocalDateTime.now())
                .build(), HttpStatus.NOT_FOUND
        );
    }

    @ExceptionHandler(RoomCreationFailedException.class)
    public ResponseEntity<ErrorResponse> handleCreateRoomFailedException() {
        return new ResponseEntity<>(ErrorResponse
                .builder()
                .errorMessage("Create room failed")
                .statusCode(400)
                .timeStamp(LocalDateTime.now())
                .build(), HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex) {

        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .collect(Collectors.joining("; "));

        return new ResponseEntity<>(ErrorResponse
                .builder()
                .errorMessage(message)
                .statusCode(400)
                .timeStamp(LocalDateTime.now())
                .build(), HttpStatus.BAD_REQUEST);
    }
}
