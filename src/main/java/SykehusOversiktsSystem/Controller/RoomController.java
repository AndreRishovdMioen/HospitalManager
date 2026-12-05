package SykehusOversiktsSystem.Controller;

import SykehusOversiktsSystem.Modules.DTO.RoomDTO;
import SykehusOversiktsSystem.Modules.Objects.Room;
import SykehusOversiktsSystem.Service.RoomService;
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
    public ResponseEntity<List<Room>> getAllRooms() {
        return ResponseEntity.ok(roomService.getAllRooms());
    }

    @GetMapping("/floor/id/{floorId}")
    public ResponseEntity<List<Room>> getAllRoomsByFloorId(@RequestParam String floorId) {
        return ResponseEntity.ok(roomService.getAllRoomsFromFloorId(Long.valueOf(floorId)));
    }

    @GetMapping("/building/id/{buildingId}")
    public ResponseEntity<List<Room>> getAllRoomsByBuildingId(@RequestParam String buildingId) {
        return ResponseEntity.ok(roomService.getAllRoomsFromBuildingId(Long.valueOf(buildingId)));
    }

    @GetMapping("/id/{roomId}")
    public ResponseEntity<Room> getRoomById(@RequestParam String roomId) {
        return ResponseEntity.ok(roomService.getRoomById(Long.valueOf(roomId)));
    }

    @PostMapping("/create")
    public ResponseEntity<Void> createNewRoom(@RequestBody RoomDTO newRoomDTO) {
        roomService.createNewRoom(newRoomDTO);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

}
