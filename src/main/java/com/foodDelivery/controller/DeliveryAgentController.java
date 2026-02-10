package com.foodDelivery.controller;

import com.foodDelivery.dto.DeliveryAgentRequest;
import com.foodDelivery.dto.DeliveryAgentResponse;
import com.foodDelivery.entity.DeliveryAgent;
import com.foodDelivery.service.DeliveryAgentService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/agents")
public class DeliveryAgentController {

    private final DeliveryAgentService deliveryAgentService;

    public DeliveryAgentController(DeliveryAgentService deliveryAgentService) {
        this.deliveryAgentService = deliveryAgentService;
    }

    @PostMapping
    public ResponseEntity<DeliveryAgentResponse> createAgent(@Valid @RequestBody DeliveryAgentRequest request) {
        DeliveryAgentResponse response = deliveryAgentService.createAgent(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeliveryAgentResponse> getAgentById(@PathVariable Long id) {
        DeliveryAgentResponse response = deliveryAgentService.getAgentById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<DeliveryAgentResponse>> getAllAgents() {
        return ResponseEntity.ok(deliveryAgentService.getAllAgents());
    }

    @GetMapping("/available")
    public ResponseEntity<List<DeliveryAgentResponse>> getAvailableAgents() {
        return ResponseEntity.ok(deliveryAgentService.getAvailableAgents());
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<DeliveryAgentResponse> updateAgentStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> statusMap) {

        DeliveryAgent.AgentStatus status =
                DeliveryAgent.AgentStatus.valueOf(statusMap.get("status"));

        return ResponseEntity.ok(deliveryAgentService.updateAgentStatus(id, status));
    }

    @PutMapping("/{id}/location")
    public ResponseEntity<DeliveryAgentResponse> updateAgentLocation(
            @PathVariable Long id,
            @RequestBody Map<String, Double> locationMap) {

        Double latitude = locationMap.get("latitude");
        Double longitude = locationMap.get("longitude");

        return ResponseEntity.ok(
                deliveryAgentService.updateAgentLocation(id, latitude, longitude)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAgent(@PathVariable Long id) {
        deliveryAgentService.deleteAgent(id);
        return ResponseEntity.noContent().build();
    }
}
