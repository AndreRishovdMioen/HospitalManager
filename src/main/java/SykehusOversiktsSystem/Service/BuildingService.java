package SykehusOversiktsSystem.Service;

import SykehusOversiktsSystem.Exceptions.BuildingNotFoundException;
import SykehusOversiktsSystem.Exceptions.BuildingCreationFailedException;
import SykehusOversiktsSystem.Modules.DTO.BuildingDTO;
import SykehusOversiktsSystem.Modules.DTO.ResponseDTO.BuildingResponseDTO;
import SykehusOversiktsSystem.Modules.Objects.Building;
import SykehusOversiktsSystem.Repository.BuildingRepository;
import SykehusOversiktsSystem.Tools.ResponseDtoMapper;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BuildingService {
    private final BuildingRepository buildingRepository;
    private final ResponseDtoMapper responseDtoMapper;

    public Building getBuildingById(Long id) {
        return buildingRepository.findById(id).orElseThrow(() -> new BuildingNotFoundException(id));
    }

    public BuildingResponseDTO getBuildingResponseDTOById(Long id) {
        return responseDtoMapper.convertBuildingToResponseDTO(getBuildingById(id));
    }

    public List<Building> getAllBuildings() {
        return buildingRepository.findAll();
    }

    public List<BuildingResponseDTO> getAllBuildingsResponseDTO() {
        List<Building> buildingList = getAllBuildings();
        List<BuildingResponseDTO> buildingResponseDTOList = new ArrayList<>();
        for(Building building : buildingList) {
            buildingResponseDTOList.add(responseDtoMapper.convertBuildingToResponseDTO(building));
        }
        return buildingResponseDTOList;
    }

    public BuildingResponseDTO createNewBuilding(BuildingDTO buildingDTO) {
        Building newBuilding = Building.builder()
                .name(buildingDTO.name())
                .build();

        try {
            buildingRepository.saveAndFlush(newBuilding);
            return responseDtoMapper.convertBuildingToResponseDTO(newBuilding);
        } catch (DataIntegrityViolationException e) {
            throw new BuildingCreationFailedException();
        }
    }

    public BuildingResponseDTO updateBuildingById(Long updateBuildingId, BuildingDTO updatedBuildingDTO) {
        if(buildingRepository.findById(updateBuildingId).isPresent()) {
            Building building = Building.builder()
                    .buildingId(updateBuildingId)
                    .name(updatedBuildingDTO.name())
                    .build();
            return responseDtoMapper.convertBuildingToResponseDTO(buildingRepository.saveAndFlush(building));
        } else {
            throw new BuildingNotFoundException(updateBuildingId);
        }
    }

    public void deleteBuildingById(Long buildingId) {
        try{
            buildingRepository.deleteById(buildingId);
        } catch (InvalidParameterException e) {
            throw new BuildingNotFoundException(buildingId);
        }
    }
}
