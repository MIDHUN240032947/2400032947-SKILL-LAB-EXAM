package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.model.Shipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShipmentRepository extends JpaRepository<Shipment, String> {
    
    List<Shipment> findByStatus(String status);
    
    List<Shipment> findByDestination(String destination);
    
    List<Shipment> findByOrigin(String origin);
    
    Optional<Shipment> findByShipmentId(String shipmentId);
}
