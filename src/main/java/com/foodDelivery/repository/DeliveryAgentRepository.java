package com.foodDelivery.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.foodDelivery.entity.DeliveryAgent;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeliveryAgentRepository extends JpaRepository<DeliveryAgent, Long> {
    
    Optional<DeliveryAgent> findByUserId(Long userId);
    
    Optional<DeliveryAgent> findByPhoneNumber(String phoneNumber);
    
    List<DeliveryAgent> findByStatus(DeliveryAgent.AgentStatus status);
    
    @Query("SELECT da FROM DeliveryAgent da WHERE da.status = 'AVAILABLE' " +
           "ORDER BY da.rating DESC, da.totalDeliveries DESC")
    List<DeliveryAgent> findAvailableAgents();
    
    boolean existsByUserId(Long userId);
    
    boolean existsByPhoneNumber(String phoneNumber);
}
