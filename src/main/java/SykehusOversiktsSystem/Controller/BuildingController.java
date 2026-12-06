package SykehusOversiktsSystem.Controller;

import SykehusOversiktsSystem.Modules.DTO.BuildingDTO;
import SykehusOversiktsSystem.Modules.DTO.ResponseDTO.BuildingResponseDTO;
import SykehusOversiktsSystem.Service.BuildingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/building")
public class BuildingController {
    @Autowired
    private final BuildingService buildingService;


    public BuildingController(BuildingService buildingService) {
        this.buildingService = buildingService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<BuildingResponseDTO>> getAllBuildings() {
        return ResponseEntity.ok(buildingService.getAllBuildingsResponseDTO());
    }

    @GetMapping("/buildingId/{buildingId}")
    public ResponseEntity<BuildingResponseDTO> getBuildingById(@PathVariable Long buildingId) {
        return ResponseEntity.ok(buildingService.getBuildingResponseDTOById(buildingId));
    }

    @PostMapping("/create")
    public ResponseEntity<BuildingResponseDTO> createNewBuilding(@Valid @RequestBody BuildingDTO newBuildingDTO) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(buildingService.createNewBuilding(newBuildingDTO));
    }

    @PutMapping("/update/buildingId/{buildingId}")
    public ResponseEntity<BuildingResponseDTO> updateBuildingById(@PathVariable Long buildingId, @Valid @RequestBody BuildingDTO updatedBuildingDTO) {
        return ResponseEntity.ok(buildingService.updateBuildingById(buildingId, updatedBuildingDTO));
    }

    @DeleteMapping("/delete/buildingId/{buildingId}")
    public ResponseEntity<Void> deleteBuildingById(@PathVariable Long buildingId) {
        buildingService.deleteBuildingById(buildingId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
