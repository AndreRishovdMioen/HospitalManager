package Service;

import Modules.DTO.RoomDTO;
import Modules.Objects.Room;
import Repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {
    private RoomRepository roomRepository;

    private Room getRoomById(Long id) {
        return roomRepository.getReferenceById(id);
    }

    private List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    private List<Room> getAllRoomsFromFloorId(Long floorId) {
        return null;
    }

    private List<Room> getAllRoomsFromBuildingId(Long buildingId) {
        return null;
    }

    private Room createNewRoom(RoomDTO roomDTO) {
        return null;
    }

    private Room updateRoom(RoomDTO roomDTO) {
        return null;
    }

    private void deleteRoom(Long id) {

    }

    // ################# TOOLS ##################
    private RoomDTO convertRoomToDTO(Room room) {
        return new RoomDTO(
                String.valueOf(room.getId()),
                String.valueOf(room.getRoomNumber()),
                String.valueOf(room.getPatientCapacity())
        );
    }

    private Room convertDTOtoRoom(RoomDTO roomDTO) {
        try {
            Room room = Room.builder()
                    .id(Long.valueOf(roomDTO.id()))
                    .roomNumber(Long.valueOf(roomDTO.roomNumber()))
                    .patientCapacity(Long.valueOf(roomDTO.patientCapacity()))
                    .build();
            return room;
        } catch(IllegalArgumentException e) {
            return null;
        }
    }
}
