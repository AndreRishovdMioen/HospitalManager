package SykehusOversiktsSystem.Controller;

import SykehusOversiktsSystem.Modules.DTO.FloorDTO;
import SykehusOversiktsSystem.Modules.DTO.ResponseDTO.FloorResponseDTO;
import SykehusOversiktsSystem.Service.FloorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/floor")
public class FloorController {
    @Autowired
    private final FloorService floorService;

    public FloorController(FloorService floorService) {
        this.floorService = floorService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<FloorResponseDTO>> getAllFloors() {
        return ResponseEntity.ok(floorService.getAllFloorsResponseDto());
    }

    @GetMapping("/floorId/{floorId}")
    public ResponseEntity<FloorResponseDTO> getFloorById(@PathVariable Long floorId) {
        return ResponseEntity.ok(floorService.getFloorResponseDtoById(floorId));
    }

    @PostMapping("/create")
    public ResponseEntity<FloorResponseDTO> createNewFloor(@Valid @RequestBody FloorDTO newFloorDTO) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(floorService.createNewFloor(newFloorDTO));
    }

    @PutMapping("/update/floorId/{floorId}")
    public ResponseEntity<FloorResponseDTO> updateFloorById(@PathVariable Long floorId, @Valid @RequestBody FloorDTO updatedFloorDTO) {
        return ResponseEntity.ok(floorService.updateFloorById(floorId, updatedFloorDTO));
    }

    @DeleteMapping("/delete/floorId/{floorId}")
    public ResponseEntity<Void> deleteFloorById(@PathVariable Long floorId) {
        floorService.deleteFloorById(floorId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
