package in.careerit.main.services;

import java.util.List;

import in.careerit.main.entities.VehicleOwnerShip;

public interface VehicleOwnershipService {

    VehicleOwnerShip assignOwner(String regNo, Long ownerId);

    VehicleOwnerShip transferOwner(String regNo, Long newOwnerId);

    List<VehicleOwnerShip> getOwnershipHistory(String regNo);
}
