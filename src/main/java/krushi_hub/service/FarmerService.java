
package krushi_hub.service;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

import krushi_hub.entity.Farmer;
import krushi_hub.repository.FarmerRepository;

@Service
public class FarmerService {

    @Autowired
    private FarmerRepository farmerRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Farmer Registration
    public Farmer registerFarmer(Farmer farmer) {

        if (farmerRepository.existsByEmail(farmer.getEmail())) {
            throw new RuntimeException("Email already registered!");
        }

        farmer.setPassword(passwordEncoder.encode(farmer.getPassword()));

        return farmerRepository.save(farmer);
    }

    // Farmer Login
    public boolean loginFarmer(String mobile, String password) {

        Farmer farmer = farmerRepository.findByMobile(mobile)
                .orElse(null);

        if (farmer == null) {
            return false;
        }

        return passwordEncoder.matches(password, farmer.getPassword());
    }

    // Get Profile using Email
    public Optional<Farmer> getFarmerProfile(String email) {
        return farmerRepository.findByEmail(email);
    }

    // Get Profile using Mobile
    public Optional<Farmer> getFarmerProfileByMobile(String mobile) {
        return farmerRepository.findByMobile(mobile);
    }

    // Update Farmer Profile
    public Farmer updateFarmerProfile(
            String mobile,
            String name,
            String email,
            String address) {

        Farmer farmer = farmerRepository.findByMobile(mobile)
                .orElseThrow(() -> new RuntimeException("Farmer not found!"));

        Optional<Farmer> existingFarmer =
                farmerRepository.findByEmail(email);

        if (existingFarmer.isPresent()
                && !existingFarmer.get().getId().equals(farmer.getId())) {
            throw new RuntimeException("Email already registered!");
        }

        farmer.setName(name);
        farmer.setEmail(email);
        farmer.setAddress(address);

        return farmerRepository.save(farmer);
    }
}
