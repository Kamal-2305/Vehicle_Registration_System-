package in.careerit.main.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.careerit.main.entities.Challan;

public interface ChallanRepository extends JpaRepository<Challan, Long>{
	
	List<Challan> findByVehicleRegNumberAndPaidFalse(String regNo);

	List<Challan> findByVehicleRegNumber(String vehicleRegNumber);
	
	
}
