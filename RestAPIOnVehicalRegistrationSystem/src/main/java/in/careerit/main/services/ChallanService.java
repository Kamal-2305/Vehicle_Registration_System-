package in.careerit.main.services;

import java.util.List;

import in.careerit.main.dto.ChallanRequestDTO;
import in.careerit.main.dto.ChallanResponseDTO;

public interface ChallanService {
	
	ChallanResponseDTO createChallan(ChallanRequestDTO dto);
	
	 ChallanResponseDTO payChallan(Long challanId);
	 
	 List<ChallanResponseDTO> getChallansByVehicle(String regNo);

	 List<ChallanResponseDTO> getUnpaidChallansByVehicle(String regNo);
}
