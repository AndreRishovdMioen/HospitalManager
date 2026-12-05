package SykehusOversiktsSystem.Service;

import SykehusOversiktsSystem.Modules.DTO.RoomDTO;
import SykehusOversiktsSystem.Modules.Objects.Room;
import SykehusOversiktsSystem.Repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.security.InvalidParameterException;
import java.util.List;

@Service
public class RoomService {
    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public Room getRoomById(Long id) {
        return roomRepository.getReferenceById(id);
    }

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public List<Room> getAllRoomsFromFloorId(Long floorId) {
        return null;
    }

    public List<Room> getAllRoomsFromBuildingId(Long buildingId) {
        return null;
    }

    public void createNewRoom(RoomDTO roomDTO) {
        Room newRoom = Room.builder()
                .roomNumber(Long.valueOf(roomDTO.id()))
                .patientCapacity(Long.valueOf(roomDTO.patientCapacity()))
                .build();
        roomRepository.save(newRoom);
    }

    public Room updateRoom(RoomDTO roomDTO) {
        return null;
    }

    public void deleteRoomById(Long id) {
        try{
            roomRepository.deleteById(id);
        } catch (InvalidParameterException e) {
            System.out.println(e);
        }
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
            System.out.println(e);
            return null;
        }
    }
}
