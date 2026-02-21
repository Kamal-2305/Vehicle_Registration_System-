package in.careerit.main.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import in.careerit.main.entities.Vehicle;
import in.careerit.main.entities.VehicleOwnerShip;

public interface VehicleOwnershipRepository 
        extends JpaRepository<VehicleOwnerShip, Long> {

    Optional<VehicleOwnerShip> 
        findByVehicleAndActiveTrue(Vehicle vehicle);

    List<VehicleOwnerShip> 
        findByVehicleOrderByFromDateDesc(Vehicle vehicle);
}
