package in.careerit.main.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.careerit.main.dto.OwnershipAssignRequest;
import in.careerit.main.dto.OwnershipHistoryResponse;
import in.careerit.main.dto.OwnershipTransferRequest;
import in.careerit.main.entities.VehicleOwnerShip;
import in.careerit.main.services.VehicleOwnershipService;

@RestController
@RequestMapping("/api/ownerships")
public class VehicleOwnershipController {

    @Autowired
    private VehicleOwnershipService ownershipService;

    @PostMapping("/assign")
    public ResponseEntity<?> assignOwner(
            @RequestBody OwnershipAssignRequest request) {

        return ResponseEntity.ok(
            ownershipService.assignOwner(
                request.getRegistrationNumber(),
                request.getOwnerId()
            )
        );
    }

    @PutMapping("/transfer")
    public ResponseEntity<?> transferOwner(
            @RequestBody OwnershipTransferRequest request) {

        return ResponseEntity.ok(
            ownershipService.transferOwner(
                request.getRegistrationNumber(),
                request.getNewOwnerId()
            )
        );
    }

    @GetMapping("/history/{regNo}")
    public ResponseEntity<List<VehicleOwnerShip>> getHistory(
            @PathVariable String regNo) {

        return ResponseEntity.ok(
            ownershipService.getOwnershipHistory(regNo)
        );
    }

}
