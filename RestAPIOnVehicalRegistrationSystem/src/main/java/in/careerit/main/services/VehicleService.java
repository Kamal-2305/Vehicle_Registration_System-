package in.careerit.main.services;

import java.util.List;

import in.careerit.main.dto.VehicleRequestDTO;
import in.careerit.main.dto.VehicleResponseDTO;

public interface VehicleService {
	
	VehicleResponseDTO registerVehicle(VehicleRequestDTO dto);
	
	VehicleResponseDTO getVehicleByRegNo(String regNo);

	public List<VehicleResponseDTO> getAllVehicles();

	VehicleResponseDTO updateVehicle(String regNo, VehicleRequestDTO dto);

	void deleteVehicle(String regNo);

}
