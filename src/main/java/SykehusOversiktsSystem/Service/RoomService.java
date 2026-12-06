package SykehusOversiktsSystem.Service;

import SykehusOversiktsSystem.Exceptions.RoomCreationFailedException;
import SykehusOversiktsSystem.Exceptions.RoomNotFoundException;
import SykehusOversiktsSystem.Modules.DTO.ResponseDTO.RoomResponseDTO;
import SykehusOversiktsSystem.Modules.DTO.RoomDTO;
import SykehusOversiktsSystem.Modules.Objects.Room;
import SykehusOversiktsSystem.Repository.RoomRepository;
import SykehusOversiktsSystem.Tools.ResponseDtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {
    private final RoomRepository roomRepository;
    private final FloorService floorService;
    private final ResponseDtoMapper responseDtoMapper;

    public Room getRoomById(Long id) {
        return roomRepository.findById(id).orElseThrow(() -> new RoomNotFoundException(id));
    }

    public RoomResponseDTO getRoomResponseDtoById(Long id) {
        return responseDtoMapper.convertRoomToResponseDTO(getRoomById(id));
    }

    public List<RoomResponseDTO> getAllRoomsResponseDto() {
        List<RoomResponseDTO> roomResponseDTOList = new ArrayList<>();
        for(Room room : getAllRooms()) {
            roomResponseDTOList.add(responseDtoMapper.convertRoomToResponseDTO(room));
        }
        return roomResponseDTOList;
    }

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public RoomResponseDTO createNewRoom(RoomDTO roomDTO) {
        Room newRoom = Room.builder()
                .roomNumber(roomDTO.roomNumber())
                .patientCapacity(roomDTO.patientCapacity())
                .roomType(roomDTO.roomType())
                .floor(floorService.getFloorById(roomDTO.floorId()))
                .build();

        try {
            roomRepository.saveAndFlush(newRoom);
            return responseDtoMapper.convertRoomToResponseDTO(newRoom);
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
            throw new RoomNotFoundException(id);
        }
    }


    // ################# TOOLS ##################

    /*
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
                    .roomId(Long.valueOf(roomDTO.roomId()))
                    .roomNumber(Long.valueOf(roomDTO.roomNumber()))
                    .patientCapacity(Long.valueOf(roomDTO.patientCapacity()))
                    .build();
            return room;
        } catch(IllegalArgumentException e) {
            System.out.println(e);
            return null;
        }
    }

     */
}
