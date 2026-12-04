package Controller;

import Service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/room")
public class RoomController {
    @Autowired
    private final RoomService roomService;


    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }
}
