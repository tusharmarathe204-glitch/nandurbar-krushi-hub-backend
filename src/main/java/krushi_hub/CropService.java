
package krushi_hub;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import krushi_hub.entity.Crop;
import krushi_hub.repository.CropRepository;

@Service
public class CropService {

    @Autowired
    private CropRepository cropRepository;

    // Add Crop
    public Crop addCrop(Crop crop) {
        return cropRepository.save(crop);
    }

    // Get All Crops
    public List<Crop> getAllCrops() {
        return cropRepository.findAll();
    }

    // Get Farmer's Crops
    public List<Crop> getFarmerCrops(String farmerMobile) {
        return cropRepository.findByFarmerMobile(farmerMobile);
    }

    // Update Crop
    public Crop updateCrop(Long id, Crop updatedCrop) {

        Crop crop = cropRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Crop not found!"));

        crop.setCropName(updatedCrop.getCropName());
        crop.setQuantity(updatedCrop.getQuantity());
        crop.setUnit(updatedCrop.getUnit());
        crop.setExpectedPrice(updatedCrop.getExpectedPrice());
        crop.setLocation(updatedCrop.getLocation());
        crop.setDescription(updatedCrop.getDescription());

        return cropRepository.save(crop);
    }

    // Delete Crop
    public void deleteCrop(Long id) {

        if (!cropRepository.existsById(id)) {
            throw new RuntimeException("Crop not found!");
        }

        cropRepository.deleteById(id);
    }
}
