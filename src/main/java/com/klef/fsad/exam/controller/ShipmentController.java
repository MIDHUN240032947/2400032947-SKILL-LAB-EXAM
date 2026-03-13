package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.service.ShipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/shipments")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ShipmentController {

    @Autowired
    private ShipmentService shipmentService;

    /**
     * Add a new shipment - POST request
     * @param shipment the shipment object from request body
     * @return response with the created shipment and status code 201
     */
    @PostMapping
    public ResponseEntity<?> addShipment(@RequestBody Shipment shipment) {
        try {
            Shipment createdShipment = shipmentService.addShipment(shipment);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Shipment created successfully");
            response.put("data", createdShipment);
            response.put("status", "SUCCESS");
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException e) {
            Map<String, Object> error = new HashMap<>();
            error.put("message", e.getMessage());
            error.put("status", "ERROR");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("message", "An error occurred while creating shipment");
            error.put("error", e.getMessage());
            error.put("status", "ERROR");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * Update a shipment - PUT request
     * @param shipmentId the ID of the shipment to update
     * @param updatedShipment the updated shipment data
     * @return response with the updated shipment and status code 200
     */
    @PutMapping("/{shipmentId}")
    public ResponseEntity<?> updateShipment(@PathVariable String shipmentId, 
                                             @RequestBody Shipment updatedShipment) {
        try {
            Shipment updated = shipmentService.updateShipment(shipmentId, updatedShipment);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Shipment updated successfully");
            response.put("data", updated);
            response.put("status", "SUCCESS");
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (IllegalArgumentException e) {
            Map<String, Object> error = new HashMap<>();
            error.put("message", e.getMessage());
            error.put("status", "ERROR");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("message", "An error occurred while updating shipment");
            error.put("error", e.getMessage());
            error.put("status", "ERROR");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * Get all shipments
     * @return list of all shipments with status code 200
     */
    @GetMapping
    public ResponseEntity<?> getAllShipments() {
        try {
            List<Shipment> shipments = shipmentService.getAllShipments();
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Shipments retrieved successfully");
            response.put("count", shipments.size());
            response.put("data", shipments);
            response.put("status", "SUCCESS");
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("message", "An error occurred while retrieving shipments");
            error.put("error", e.getMessage());
            error.put("status", "ERROR");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * Get shipment by ID
     * @param shipmentId the ID to search for
     * @return the shipment if found with status code 200
     */
    @GetMapping("/{shipmentId}")
    public ResponseEntity<?> getShipmentById(@PathVariable String shipmentId) {
        try {
            Optional<Shipment> shipment = shipmentService.getShipmentById(shipmentId);
            if (shipment.isPresent()) {
                Map<String, Object> response = new HashMap<>();
                response.put("message", "Shipment retrieved successfully");
                response.put("data", shipment.get());
                response.put("status", "SUCCESS");
                return ResponseEntity.status(HttpStatus.OK).body(response);
            } else {
                Map<String, Object> error = new HashMap<>();
                error.put("message", "Shipment with ID: " + shipmentId + " not found");
                error.put("status", "ERROR");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("message", "An error occurred while retrieving shipment");
            error.put("error", e.getMessage());
            error.put("status", "ERROR");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * Get shipments by status
     * @param status the status to filter by
     * @return list of shipments with the given status
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<?> getShipmentsByStatus(@PathVariable String status) {
        try {
            List<Shipment> shipments = shipmentService.getShipmentsByStatus(status);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Shipments with status '" + status + "' retrieved successfully");
            response.put("count", shipments.size());
            response.put("data", shipments);
            response.put("status", "SUCCESS");
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("message", "An error occurred while retrieving shipments");
            error.put("error", e.getMessage());
            error.put("status", "ERROR");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * Get shipments by destination
     * @param destination the destination to filter by
     * @return list of shipments going to the destination
     */
    @GetMapping("/destination/{destination}")
    public ResponseEntity<?> getShipmentsByDestination(@PathVariable String destination) {
        try {
            List<Shipment> shipments = shipmentService.getShipmentsByDestination(destination);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Shipments to '" + destination + "' retrieved successfully");
            response.put("count", shipments.size());
            response.put("data", shipments);
            response.put("status", "SUCCESS");
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("message", "An error occurred while retrieving shipments");
            error.put("error", e.getMessage());
            error.put("status", "ERROR");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * Delete a shipment
     * @param shipmentId the ID of the shipment to delete
     * @return response with status code 200 on success
     */
    @DeleteMapping("/{shipmentId}")
    public ResponseEntity<?> deleteShipment(@PathVariable String shipmentId) {
        try {
            shipmentService.deleteShipment(shipmentId);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Shipment deleted successfully");
            response.put("shipmentId", shipmentId);
            response.put("status", "SUCCESS");
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (IllegalArgumentException e) {
            Map<String, Object> error = new HashMap<>();
            error.put("message", e.getMessage());
            error.put("status", "ERROR");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("message", "An error occurred while deleting shipment");
            error.put("error", e.getMessage());
            error.put("status", "ERROR");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
}
