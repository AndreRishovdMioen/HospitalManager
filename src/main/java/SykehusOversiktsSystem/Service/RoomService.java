package SykehusOversiktsSystem.Service;

import SykehusOversiktsSystem.Exceptions.RoomCreationFailedException;
import SykehusOversiktsSystem.Exceptions.RoomNotFoundException;
import SykehusOversiktsSystem.Modules.DTO.RoomDTO;
import SykehusOversiktsSystem.Modules.Objects.Room;
import SykehusOversiktsSystem.Repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.security.InvalidParameterException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {
    private final RoomRepository roomRepository;

    public Room getRoomById(Long id) {
        return roomRepository.findById(id).orElseThrow(() -> new RoomNotFoundException(id));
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

    public Room createNewRoom(RoomDTO roomDTO) {
        Room newRoom = Room.builder()
                .roomNumber(roomDTO.roomNumber())
                .patientCapacity(roomDTO.patientCapacity())
                .build();

        try {
            roomRepository.saveAndFlush(newRoom);
            return newRoom;
        } catch (DataIntegrityViolationException e) {
            throw new RoomCreationFailedException();
        }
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
                room.getId(),
                room.getRoomNumber(),
                room.getPatientCapacity()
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
