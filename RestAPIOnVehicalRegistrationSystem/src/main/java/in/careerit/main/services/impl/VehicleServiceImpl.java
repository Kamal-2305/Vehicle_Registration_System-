package in.careerit.main.services.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.careerit.main.dto.VehicleRequestDTO;
import in.careerit.main.dto.VehicleResponseDTO;
import in.careerit.main.entities.Vehicle;
import in.careerit.main.entities.VehicleStatus;
import in.careerit.main.exception.VehicleNotFoundException;
import in.careerit.main.repositories.VehicleRepository;
import in.careerit.main.services.VehicleService;
@Service
public class VehicleServiceImpl implements VehicleService{

	@Autowired
	private VehicleRepository vehicleRepository;
	
	@Override
	public VehicleResponseDTO registerVehicle(VehicleRequestDTO dto) {
		if(vehicleRepository.existsByEngineNumber(dto.getEngineNumber()))
			throw new RuntimeException("Engine Number already exist");
		
		if(vehicleRepository.existsByChassisNumber(dto.getChassisNumber()))
			throw new RuntimeException("Chassis Number already exist");
		
		Vehicle vehicle = new Vehicle();
        vehicle.setRegistrationNumber(dto.getRegistrationNumber());
        vehicle.setVehicleType(dto.getVehicleType());
        vehicle.setEngineNumber(dto.getEngineNumber());
        vehicle.setChassisNumber(dto.getChassisNumber());
        vehicle.setStatus(VehicleStatus.ACTIVE);
        vehicle.setRegistrationDate(LocalDate.now());

        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        return mapToResponse(savedVehicle);
	}

	@Override
	public VehicleResponseDTO getVehicleByRegNo(String regNo) {
		 Vehicle vehicle = vehicleRepository.findById(regNo)
				 .orElseThrow(() ->
				    new VehicleNotFoundException("Vehicle not found with reg no: " + regNo)
				);

	        return mapToResponse(vehicle);
	}
	
	private VehicleResponseDTO mapToResponse(Vehicle vehicle) {

	    VehicleResponseDTO response = new VehicleResponseDTO();
	    response.setRegistrationNumber(vehicle.getRegistrationNumber());
	    response.setVehicleType(vehicle.getVehicleType());
	    response.setStatus(vehicle.getStatus());
	    response.setRegistrationDate(vehicle.getRegistrationDate());

	    return response;
	}

	@Override
	public List<VehicleResponseDTO> getAllVehicles() {
	    return vehicleRepository.findAll()
	            .stream()
	            .map(this::mapToResponse)
	            .toList();
	}

	@Override
	public VehicleResponseDTO updateVehicle(String regNo, VehicleRequestDTO dto) {

	    Vehicle vehicle = vehicleRepository.findById(regNo)
	        .orElseThrow(() ->
	            new VehicleNotFoundException("Vehicle not found with regNo " + regNo));

	    // update only if value is present
	    if (dto.getVehicleType() != null) {
	        vehicle.setVehicleType(dto.getVehicleType());
	    }

	    if (dto.getEngineNumber() != null) {
	        vehicle.setEngineNumber(dto.getEngineNumber());
	    }

	    if (dto.getChassisNumber() != null) {
	        vehicle.setChassisNumber(dto.getChassisNumber());
	    }

	    Vehicle updated = vehicleRepository.save(vehicle);
	    return mapToResponse(updated);
	}


	@Override
	public void deleteVehicle(String regNo) {

	    Vehicle vehicle = vehicleRepository.findById(regNo)
	    		.orElseThrow(() ->
	            new VehicleNotFoundException("Vehicle not found with regNo " + regNo));

	    vehicleRepository.delete(vehicle);
	}

}
