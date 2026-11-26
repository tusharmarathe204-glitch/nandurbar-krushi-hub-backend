
package krushi_hub;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import krushi_hub.entity.Farmer;
import krushi_hub.service.FarmerService;

@RestController
@RequestMapping("/api/farmers")
@CrossOrigin(origins = "*")
public class FarmerController {

    @Autowired
    private FarmerService farmerService;

    // Farmer Registration API
    @PostMapping("/register")
    public String registerFarmer(@RequestBody Farmer farmer) {

        farmerService.registerFarmer(farmer);

        return "Farmer Registered Successfully!";
    }

    // Farmer Login API
    @PostMapping("/login")
    public Map<String, Object> loginFarmer(
            @RequestBody Map<String, String> loginData) {

        String mobile = loginData.get("mobile");
        String password = loginData.get("password");

        boolean loginSuccess =
                farmerService.loginFarmer(mobile, password);

        Map<String, Object> response = new HashMap<>();

        if (loginSuccess) {
            response.put("status", "success");
            response.put("message", "Farmer Login Successful!");
        } else {
            response.put("status", "error");
            response.put("message",
                    "Invalid Mobile Number or Password!");
        }

        return response;
    }

    // Get Farmer Profile using Email
    @GetMapping("/profile/{email}")
    public Map<String, Object> getFarmerProfile(
            @PathVariable String email) {

        Optional<Farmer> farmerOptional =
                farmerService.getFarmerProfile(email);

        Map<String, Object> response = new HashMap<>();

        if (farmerOptional.isPresent()) {

            Farmer farmer = farmerOptional.get();

            response.put("status", "success");
            response.put("id", farmer.getId());
            response.put("name", farmer.getName());
            response.put("email", farmer.getEmail());
            response.put("mobile", farmer.getMobile());
            response.put("address", farmer.getAddress());

        } else {

            response.put("status", "error");
            response.put("message", "Farmer Not Found!");
        }

        return response;
    }

    // Get Farmer Profile using Mobile Number
    @GetMapping("/profile/mobile/{mobile}")
    public Map<String, Object> getFarmerProfileByMobile(
            @PathVariable String mobile) {

        Optional<Farmer> farmerOptional =
                farmerService.getFarmerProfileByMobile(mobile);

        Map<String, Object> response = new HashMap<>();

        if (farmerOptional.isPresent()) {

            Farmer farmer = farmerOptional.get();

            response.put("status", "success");
            response.put("id", farmer.getId());
            response.put("name", farmer.getName());
            response.put("email", farmer.getEmail());
            response.put("mobile", farmer.getMobile());
            response.put("address", farmer.getAddress());

        } else {

            response.put("status", "error");
            response.put("message", "Farmer Not Found!");
        }

        return response;
    }

    // Update Farmer Profile API
    @PutMapping("/update-profile/{mobile}")
    public Map<String, Object> updateFarmerProfile(
            @PathVariable String mobile,
            @RequestBody Map<String, String> profileData) {

        Map<String, Object> response = new HashMap<>();

        try {

            Farmer updatedFarmer =
                    farmerService.updateFarmerProfile(
                            mobile,
                            profileData.get("name"),
                            profileData.get("email"),
                            profileData.get("address")
                    );

            response.put("status", "success");
            response.put("message", "Profile Updated Successfully!");
            response.put("name", updatedFarmer.getName());
            response.put("email", updatedFarmer.getEmail());
            response.put("mobile", updatedFarmer.getMobile());
            response.put("address", updatedFarmer.getAddress());

        } catch (RuntimeException e) {

            response.put("status", "error");
            response.put("message", e.getMessage());
        }

        return response;
    }
}
