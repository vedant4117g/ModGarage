package com.modgarage;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/mods")
@CrossOrigin(origins = "*")
public class CatalogController {

    @GetMapping
    public Map<String, Object> getCatalog() {
        var cars = List.of(
            Map.of("id", "m340i", "name", "BMW M340i", "basePrice", 7500000, "baseHp", 374),
            Map.of("id", "mustang", "name", "Ford Mustang GT", "basePrice", 8000000, "baseHp", 450),
            Map.of("id", "fortuner", "name", "Toyota Fortuner", "basePrice", 4500000, "baseHp", 201)
        );

        var mods = List.of(
            Map.of("id", "alloy", "name", "20-inch Forged Alloy Wheels", "price", 180000, "hp", 0),
            Map.of("id", "wrap", "name", "Matte Black Stealth Wrap", "price", 120000, "hp", 0),
            Map.of("id", "spoiler", "name", "Carbon Fiber Rear Spoiler", "price", 65000, "hp", 5),
            Map.of("id", "exhaust", "name", "Performance Exhaust System", "price", 220000, "hp", 22),
            Map.of("id", "tune", "name", "Stage-1 ECU Tune", "price", 85000, "hp", 45)
        );

        return Map.of("cars", cars, "mods", mods);
    }
}
