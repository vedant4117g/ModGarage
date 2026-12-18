package com.modgarage;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin(origins = "*")
public class RequestController {

    private final BuildRequestRepository repository;

    public RequestController(BuildRequestRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public BuildRequest createRequest(@RequestBody Map<String, Object> payload) {
        BuildRequest req = new BuildRequest();
        req.setBuildId("MG-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase());
        req.setCustomerName(String.valueOf(payload.getOrDefault("customerName", "")));
        req.setPhone(String.valueOf(payload.getOrDefault("phone", "")));
        req.setCarId(String.valueOf(payload.getOrDefault("carId", "")));
        req.setModIds(String.valueOf(payload.getOrDefault("modIds", "")));
        req.setStatus("SUBMITTED");
        return repository.save(req);
    }

    @GetMapping
    public List<BuildRequest> getAllRequests() {
        return repository.findAll();
    }
}
