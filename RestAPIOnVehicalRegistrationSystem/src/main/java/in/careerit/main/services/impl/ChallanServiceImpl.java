package in.careerit.main.services.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.careerit.main.dto.ChallanRequestDTO;
import in.careerit.main.dto.ChallanResponseDTO;
import in.careerit.main.entities.Challan;
import in.careerit.main.exception.AlreadyPaidException;
import in.careerit.main.exception.ResourceNotFoundException;
import in.careerit.main.repositories.ChallanRepository;
import in.careerit.main.services.ChallanService;

@Service
public class ChallanServiceImpl implements ChallanService {

    @Autowired
    private ChallanRepository challanRepository;

    @Override
    public ChallanResponseDTO createChallan(ChallanRequestDTO dto) {

        Challan challan = new Challan();
        challan.setVehicleRegNumber(dto.getVehicleRegNumber());
        challan.setViolationType(dto.getViolationType());
        challan.setFineAmount(dto.getFineAmount());
        challan.setPaid(false);
        challan.setChallanDate(LocalDate.now());

        Challan saved = challanRepository.save(challan);

        ChallanResponseDTO response = new ChallanResponseDTO();
        response.setChallanId(saved.getChallanId());
        response.setVehicleRegNumber(saved.getVehicleRegNumber());
        response.setViolationType(saved.getViolationType());
        response.setFineAmount(saved.getFineAmount());
        response.setPaid(saved.isPaid());
        response.setChallanDate(saved.getChallanDate());

        return response;
    }

    @Override
    public ChallanResponseDTO payChallan(Long challanId) {

        Challan challan = challanRepository.findById(challanId)
                .orElseThrow(() -> new ResourceNotFoundException("Challan not found"));

        if (challan.isPaid()) {
            throw new AlreadyPaidException("Challan already paid");
        }

        challan.setPaid(true);
        Challan saved = challanRepository.save(challan);

        ChallanResponseDTO response = new ChallanResponseDTO();
        response.setChallanId(saved.getChallanId());
        response.setVehicleRegNumber(saved.getVehicleRegNumber());
        response.setFineAmount(saved.getFineAmount());
        response.setPaid(saved.isPaid());
        response.setChallanDate(saved.getChallanDate());

        return response;
    }


    @Override
    public List<ChallanResponseDTO> getChallansByVehicle(String regNo) {

        return challanRepository.findByVehicleRegNumber(regNo)
                .stream()
                .map(challan -> {
                    ChallanResponseDTO dto = new ChallanResponseDTO();
                    dto.setChallanId(challan.getChallanId());
                    dto.setVehicleRegNumber(challan.getVehicleRegNumber());
                    dto.setViolationType(challan.getViolationType());
                    dto.setFineAmount(challan.getFineAmount());
                    dto.setPaid(challan.isPaid());
                    dto.setChallanDate(challan.getChallanDate());
                    return dto;
                })
                .toList();
    }

    @Override
    public List<ChallanResponseDTO> getUnpaidChallansByVehicle(String regNo) {

        return challanRepository
                .findByVehicleRegNumberAndPaidFalse(regNo)
                .stream()
                .map(challan -> {
                    ChallanResponseDTO dto = new ChallanResponseDTO();
                    dto.setChallanId(challan.getChallanId());
                    dto.setVehicleRegNumber(challan.getVehicleRegNumber());
                    dto.setViolationType(challan.getViolationType());
                    dto.setFineAmount(challan.getFineAmount());
                    dto.setPaid(challan.isPaid());
                    dto.setChallanDate(challan.getChallanDate());
                    return dto;
                })
                .toList();
    }

    
}
