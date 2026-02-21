package in.careerit.main.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import in.careerit.main.entities.Owner;
import in.careerit.main.services.OwnerService;

@RestController
@RequestMapping("/api/owners")
public class OwnerController {

    @Autowired
    private OwnerService ownerService;

    // Create Owner
    @PostMapping
    public ResponseEntity<Owner> createOwner(@RequestBody Owner owner) {
        return new ResponseEntity<>(ownerService.createOwner(owner), HttpStatus.CREATED);
    }

    // Get Owner by Aadhar
    @GetMapping("/{aadhar}")
    public ResponseEntity<Owner> getOwner(@PathVariable String aadhar) {
        return ResponseEntity.ok(ownerService.getOwnerByAadhar(aadhar));
    }
}
