package SykehusOversiktsSystem.Controller;

import SykehusOversiktsSystem.Modules.DTO.ResponseDTO.RoomResponseDTO;
import SykehusOversiktsSystem.Modules.DTO.RoomDTO;
import SykehusOversiktsSystem.Modules.Objects.Room;
import SykehusOversiktsSystem.Service.RoomService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/room")
public class RoomController {
    @Autowired
    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping("/test")
    public ResponseEntity<Void> test() {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/all")
    public ResponseEntity<List<RoomResponseDTO>> getAllRooms() {
        return ResponseEntity.ok(roomService.getAllRoomsResponseDto());
    }

    @GetMapping("/roomId/{roomId}")
    public ResponseEntity<RoomResponseDTO> getRoomById(@PathVariable Long roomId) {
        return ResponseEntity.ok(roomService.getRoomResponseDtoById(roomId));
    }

    @PostMapping("/create")
    public ResponseEntity<RoomResponseDTO> createNewRoom(@Valid @RequestBody RoomDTO newRoomDTO) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(roomService.createNewRoom(newRoomDTO));
    }

    @DeleteMapping("/delete/roomId/{roomId}")
    public ResponseEntity<Void> deleteRoomById(@PathVariable Long roomId) {
        roomService.deleteRoomById(roomId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
