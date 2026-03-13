package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ShipmentService {

    @Autowired
    private ShipmentRepository shipmentRepository;

    /**
     * Add a new shipment
     * @param shipment the shipment object to save
     * @return the saved shipment
     * @throws IllegalArgumentException if shipmentId is null or empty
     */
    public Shipment addShipment(Shipment shipment) {
        if (shipment.getShipmentId() == null || shipment.getShipmentId().trim().isEmpty()) {
            throw new IllegalArgumentException("Shipment ID cannot be null or empty");
        }
        
        Optional<Shipment> existingShipment = shipmentRepository.findById(shipment.getShipmentId());
        if (existingShipment.isPresent()) {
            throw new IllegalArgumentException("Shipment with ID: " + shipment.getShipmentId() + " already exists");
        }

        return shipmentRepository.save(shipment);
    }

    /**
     * Update an existing shipment using PUT
     * @param shipmentId the ID of the shipment to update
     * @param updatedShipment the updated shipment data
     * @return the updated shipment
     * @throws IllegalArgumentException if shipment not found
     */
    public Shipment updateShipment(String shipmentId, Shipment updatedShipment) {
        Optional<Shipment> existingShipment = shipmentRepository.findById(shipmentId);
        
        if (!existingShipment.isPresent()) {
            throw new IllegalArgumentException("Shipment with ID: " + shipmentId + " not found");
        }

        Shipment shipment = existingShipment.get();
        
        // Update fields
        if (updatedShipment.getName() != null) {
            shipment.setName(updatedShipment.getName());
        }
        if (updatedShipment.getDate() != null) {
            shipment.setDate(updatedShipment.getDate());
        }
        if (updatedShipment.getStatus() != null) {
            shipment.setStatus(updatedShipment.getStatus());
        }
        if (updatedShipment.getQuantity() != null) {
            shipment.setQuantity(updatedShipment.getQuantity());
        }
        if (updatedShipment.getOrigin() != null) {
            shipment.setOrigin(updatedShipment.getOrigin());
        }
        if (updatedShipment.getDestination() != null) {
            shipment.setDestination(updatedShipment.getDestination());
        }
        if (updatedShipment.getCarrier() != null) {
            shipment.setCarrier(updatedShipment.getCarrier());
        }
        if (updatedShipment.getWeight() != null) {
            shipment.setWeight(updatedShipment.getWeight());
        }
        if (updatedShipment.getSpecialInstructions() != null) {
            shipment.setSpecialInstructions(updatedShipment.getSpecialInstructions());
        }

        return shipmentRepository.save(shipment);
    }

    /**
     * Get all shipments
     * @return list of all shipments
     */
    public List<Shipment> getAllShipments() {
        return shipmentRepository.findAll();
    }

    /**
     * Get shipment by ID
     * @param shipmentId the ID to search for
     * @return the shipment if found
     */
    public Optional<Shipment> getShipmentById(String shipmentId) {
        return shipmentRepository.findById(shipmentId);
    }

    /**
     * Get shipments by status
     * @param status the status to filter by
     * @return list of shipments with the given status
     */
    public List<Shipment> getShipmentsByStatus(String status) {
        return shipmentRepository.findByStatus(status);
    }

    /**
     * Get shipments by destination
     * @param destination the destination to filter by
     * @return list of shipments going to the destination
     */
    public List<Shipment> getShipmentsByDestination(String destination) {
        return shipmentRepository.findByDestination(destination);
    }

    /**
     * Delete a shipment
     * @param shipmentId the ID of the shipment to delete
     * @throws IllegalArgumentException if shipment not found
     */
    public void deleteShipment(String shipmentId) {
        Optional<Shipment> shipment = shipmentRepository.findById(shipmentId);
        if (!shipment.isPresent()) {
            throw new IllegalArgumentException("Shipment with ID: " + shipmentId + " not found");
        }
        shipmentRepository.deleteById(shipmentId);
    }
}
