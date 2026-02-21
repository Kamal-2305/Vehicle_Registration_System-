								package in.careerit.main.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.careerit.main.dto.VehicleRequestDTO;
import in.careerit.main.dto.VehicleResponseDTO;
import in.careerit.main.services.VehicleService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

	@Autowired
	private VehicleService vehicleService;

	// Register Vehicle
	@PostMapping
	public ResponseEntity<VehicleResponseDTO> registerVehicle(
	        @Valid @RequestBody VehicleRequestDTO dto) {

	    VehicleResponseDTO response = vehicleService.registerVehicle(dto);
	    return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	
	// Get Vehicle by Reg No
    @GetMapping("/{regNo}")
    public ResponseEntity<VehicleResponseDTO> getVehicle(
            @PathVariable String regNo) {

        VehicleResponseDTO response = vehicleService.getVehicleByRegNo(regNo);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping
    public ResponseEntity<List<VehicleResponseDTO>> getAllVehicles() {
        return ResponseEntity.ok(vehicleService.getAllVehicles());
    }

    @PutMapping("/{regNo}")
    public ResponseEntity<VehicleResponseDTO> updateVehicle(
            @PathVariable String regNo,
            @RequestBody VehicleRequestDTO dto) {

        return ResponseEntity.ok(vehicleService.updateVehicle(regNo, dto));
    }

    @DeleteMapping("/{regNo}")
    public ResponseEntity<String> deleteVehicle(@PathVariable String regNo) {
        vehicleService.deleteVehicle(regNo);
        return ResponseEntity.ok("Vehicle deleted successfully");
    }

}
