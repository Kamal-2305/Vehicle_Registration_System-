package in.careerit.main.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import in.careerit.main.entities.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, String>{
	
	boolean existsByEngineNumber(String engineNumber);
	
	boolean existsByChassisNumber(String chassisNumber);
}
