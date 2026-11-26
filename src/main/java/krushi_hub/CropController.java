
package krushi_hub;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import krushi_hub.entity.Crop;
import krushi_hub.repository.CropRepository;

@RestController
@RequestMapping("/api/crops")
@CrossOrigin(origins = "*")
public class CropController {

    @Autowired
    private CropService cropService;

    // Add Crop
    @PostMapping("/add")
    public Crop addCrop(@RequestBody Crop crop) {
        return cropService.addCrop(crop);
    }

    // Get All Crops
    @GetMapping("/all")
    public List<Crop> getAllCrops() {
        return cropService.getAllCrops();
    }

    // Get Farmer's Crops
    @GetMapping("/farmer/{mobile}")
    public List<Crop> getFarmerCrops(
            @PathVariable String mobile) {
        return cropService.getFarmerCrops(mobile);
    }

    // Update Crop
    @PutMapping("/update/{id}")
    public Crop updateCrop(
            @PathVariable Long id,
            @RequestBody Crop crop) {
        return cropService.updateCrop(id, crop);
    }

    // Delete Crop
    @DeleteMapping("/delete/{id}")
    public String deleteCrop(@PathVariable Long id) {
        cropService.deleteCrop(id);
        return "Crop Deleted Successfully!";
    }
}
