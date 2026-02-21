package in.careerit.main.services.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.careerit.main.dto.OwnershipHistoryResponse;
import in.careerit.main.entities.Owner;
import in.careerit.main.entities.Vehicle;
import in.careerit.main.entities.VehicleOwnerShip;
import in.careerit.main.repositories.OwnerRepository;
import in.careerit.main.repositories.VehicleOwnershipRepository;
import in.careerit.main.repositories.VehicleRepository;
import in.careerit.main.services.VehicleOwnershipService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VehicleOwnershipServiceImpl implements VehicleOwnershipService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private OwnerRepository ownerRepository;

    @Autowired
    private VehicleOwnershipRepository ownershipRepository;

    @Transactional
    @Override
    public VehicleOwnerShip assignOwner(String regNo, Long ownerId) {

        regNo = regNo.trim().toUpperCase();

        Vehicle vehicle = vehicleRepository.findById(regNo)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        Owner owner = ownerRepository.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("Owner not found"));

        // Close existing ownership if present
        ownershipRepository.findByVehicleAndActiveTrue(vehicle)
                .ifPresent(old -> {
                    old.setActive(false);
                    old.setToDate(LocalDate.now());
                    ownershipRepository.save(old);
                });

        VehicleOwnerShip ownership = new VehicleOwnerShip();
        ownership.setVehicle(vehicle);
        ownership.setOwner(owner);
        ownership.setFromDate(LocalDate.now());
        ownership.setActive(true);
        ownership.setToDate(null);   

        return ownershipRepository.save(ownership);
    }

    @Transactional
    @Override
    public VehicleOwnerShip transferOwner(String regNo, Long newOwnerId) {

        regNo = regNo.trim().toUpperCase();

        Vehicle vehicle = vehicleRepository.findById(regNo)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        VehicleOwnerShip currentOwnership =
                ownershipRepository.findByVehicleAndActiveTrue(vehicle)
                .orElseThrow(() -> new RuntimeException("No active ownership found"));

        currentOwnership.setActive(false);
        currentOwnership.setToDate(LocalDate.now());
        ownershipRepository.save(currentOwnership);

        Owner newOwner = ownerRepository.findById(newOwnerId)
                .orElseThrow(() -> new RuntimeException("New owner not found"));

        VehicleOwnerShip newOwnership = new VehicleOwnerShip();
        newOwnership.setVehicle(vehicle);
        newOwnership.setOwner(newOwner);
        newOwnership.setFromDate(LocalDate.now());
        newOwnership.setActive(true);
        newOwnership.setToDate(null);  

        return ownershipRepository.save(newOwnership);
    }

    @Transactional(readOnly = true)
    @Override
    public List getOwnershipHistory(String regNo) {
        Vehicle vehicle = vehicleRepository.findById(regNo)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        return ownershipRepository.findByVehicleOrderByFromDateDesc(vehicle)
                .stream()
                .map(o -> {
                    OwnershipHistoryResponse dto = new OwnershipHistoryResponse();
                    dto.setOwnershipId(o.getId());
                    dto.setOwnerName(o.getOwner().getName());
                    dto.setOwnerAadhar(o.getOwner().getAadharNumber());
                    dto.setFromDate(o.getFromDate());
                    dto.setToDate(o.getToDate());
                    dto.setActive(o.isActive());
                    return dto;
                })
                .toList();
    }


}
