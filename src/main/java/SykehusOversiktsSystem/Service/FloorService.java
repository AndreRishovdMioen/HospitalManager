package SykehusOversiktsSystem.Service;

import SykehusOversiktsSystem.Exceptions.BuildingNotFoundException;
import SykehusOversiktsSystem.Exceptions.FloorCreationFailedException;
import SykehusOversiktsSystem.Exceptions.FloorNotFoundException;
import SykehusOversiktsSystem.Modules.DTO.BuildingDTO;
import SykehusOversiktsSystem.Modules.DTO.FloorDTO;
import SykehusOversiktsSystem.Modules.DTO.ResponseDTO.BuildingResponseDTO;
import SykehusOversiktsSystem.Modules.DTO.ResponseDTO.FloorResponseDTO;
import SykehusOversiktsSystem.Modules.Objects.Building;
import SykehusOversiktsSystem.Modules.Objects.Floor;
import SykehusOversiktsSystem.Repository.FloorRepository;
import SykehusOversiktsSystem.Tools.ResponseDtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FloorService {
    private final FloorRepository floorRepository;
    private final ResponseDtoMapper responseDtoMapper;
    private final BuildingService buildingService;

    public Floor getFloorById(Long id) {
        return floorRepository.findById(id).orElseThrow(() -> new FloorNotFoundException(id));
    }

    public FloorResponseDTO getFloorResponseDtoById(Long id) {
        return responseDtoMapper.convertFloorToResponseDTO(getFloorById(id));
    }

    public List<Floor> getAllFloors() {
        return floorRepository.findAll();
    }

    public List<FloorResponseDTO> getAllFloorsResponseDto() {
        List<FloorResponseDTO> floorResponseDTOList = new ArrayList<>();
        for(Floor floor : getAllFloors()) {
            floorResponseDTOList.add(responseDtoMapper.convertFloorToResponseDTO(floor));
        }
        return floorResponseDTOList;
    }

    public FloorResponseDTO createNewFloor(FloorDTO floorDTO) {
        Floor newFloor = Floor.builder()
                .floorNumber(floorDTO.floorNumber())
                .building(buildingService.getBuildingById(floorDTO.buildingId()))
                .roomList(new ArrayList<>())
                .build();

        try {
            floorRepository.saveAndFlush(newFloor);
            return responseDtoMapper.convertFloorToResponseDTO(newFloor);
        } catch (DataIntegrityViolationException e) {
            throw new FloorCreationFailedException();
        }
    }

    public FloorResponseDTO updateFloorById(Long updateFloorId, FloorDTO updatedFloorDTO) {
        Floor oldFloor = getFloorById(updateFloorId);
        Floor floor = Floor.builder()
                .floorId(updateFloorId)
                .floorNumber(updatedFloorDTO.floorNumber())
                .building(buildingService.getBuildingById(updatedFloorDTO.buildingId()))
                .roomList(oldFloor.getRoomList())
                .build();
        return responseDtoMapper.convertFloorToResponseDTO(floorRepository.saveAndFlush(floor));
    }

    public void deleteFloorById(Long floorId) {
        try{
            floorRepository.deleteById(floorId);
        } catch (InvalidParameterException e) {
            throw new FloorNotFoundException(floorId);
        }
    }
}
