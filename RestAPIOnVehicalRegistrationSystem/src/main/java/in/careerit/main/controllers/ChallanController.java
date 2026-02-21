package in.careerit.main.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.careerit.main.dto.ChallanRequestDTO;
import in.careerit.main.dto.ChallanResponseDTO;
import in.careerit.main.services.ChallanService;

@RestController
@RequestMapping("/api/challans")
public class ChallanController {

	@Autowired
	private ChallanService challanService;
	
	// Create Challan
	@PostMapping
	public ResponseEntity<ChallanResponseDTO> createChallan(
	        @RequestBody ChallanRequestDTO dto) {
	    return ResponseEntity.ok(challanService.createChallan(dto));
	}

	@PutMapping("/pay/{challanId}")
    public ResponseEntity<ChallanResponseDTO> payChallan(
            @PathVariable Long challanId) {
        return ResponseEntity.ok(challanService.payChallan(challanId));
    }
	
	@GetMapping("/vehicle/{regNo}")
	public ResponseEntity<?> getChallansByVehicle(
	        @PathVariable String regNo) {
	    return ResponseEntity.ok(
	            challanService.getChallansByVehicle(regNo)
	    );
	}

	@GetMapping("/vehicle/{regNo}/unpaid")
	public ResponseEntity<?> getUnpaidChallans(
	        @PathVariable String regNo) {

	    return ResponseEntity.ok(
	            challanService.getUnpaidChallansByVehicle(regNo)
	    );
	}

	
}
