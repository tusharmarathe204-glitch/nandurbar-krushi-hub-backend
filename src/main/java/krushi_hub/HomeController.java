package krushi_hub;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Welcome to Nandurbar Krushi Hub Backend!";
    }

    @GetMapping("/api/status")
    public String status() {
        return "Backend is Running Successfully!";
    }
}