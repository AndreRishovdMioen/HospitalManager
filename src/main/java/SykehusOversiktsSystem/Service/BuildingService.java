package SykehusOversiktsSystem.Service;

import SykehusOversiktsSystem.Exceptions.BuildingNotFoundException;
import SykehusOversiktsSystem.Exceptions.BuildingCreationFailedException;
import SykehusOversiktsSystem.Modules.DTO.BuildingDTO;
import SykehusOversiktsSystem.Modules.Objects.Building;
import SykehusOversiktsSystem.Repository.BuildingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.security.InvalidParameterException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BuildingService {
    private final BuildingRepository buildingRepository;

    public Building getBuildingById(Long id) {
        return buildingRepository.findById(id).orElseThrow(() -> new BuildingNotFoundException(id));
    }

    public List<Building> getAllBuildings() {
        return buildingRepository.findAll();
    }

    public Building createNewBuilding(BuildingDTO buildingDTO) {
        Building newBuilding = Building.builder()
                .name(buildingDTO.name())
                .build();

        try {
            buildingRepository.saveAndFlush(newBuilding);
            return newBuilding;
        } catch (DataIntegrityViolationException e) {
            throw new BuildingCreationFailedException();
        }
    }

    public void deleteBuildingById(Long buildingId) {
        try{
            buildingRepository.deleteById(buildingId);
        } catch (InvalidParameterException e) {
            System.out.println(e);
        }
    }
}
