package in.careerit.main.services;

import in.careerit.main.entities.Owner;

public interface OwnerService {

    Owner createOwner(Owner owner);

    Owner getOwnerByAadhar(String aadharNumber);
}
