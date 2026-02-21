package in.careerit.main.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.careerit.main.entities.Owner;
import in.careerit.main.repositories.OwnerRepository;
import in.careerit.main.services.OwnerService;

@Service
public class OwnerServiceImpl implements OwnerService {

    @Autowired
    private OwnerRepository ownerRepository;

    @Override
    public Owner createOwner(Owner owner) {
        return ownerRepository.save(owner);
    }

    @Override
    public Owner getOwnerByAadhar(String aadharNumber) {
        return ownerRepository.findByAadharNumber(aadharNumber)
                .orElseThrow(() -> new RuntimeException("Owner not found"));
    }
}
