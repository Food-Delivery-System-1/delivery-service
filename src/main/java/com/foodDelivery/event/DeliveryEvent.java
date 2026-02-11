package com.foodDelivery.event;

import java.time.LocalDateTime;

public class DeliveryEvent {
    
    private String eventType; // DELIVERY_ASSIGNED, DELIVERY_PICKED_UP, DELIVERY_IN_TRANSIT, DELIVERY_DELIVERED, DELIVERY_FAILED
    private Long deliveryId;
    private Long orderId;
    private Long deliveryAgentId;
    private String deliveryAgentName;
    private String deliveryAgentPhone;
    private String status;
    private Double currentLatitude;
    private Double currentLongitude;
    private LocalDateTime estimatedDeliveryTime;
    private String remarks;
    private LocalDateTime timestamp;

    // Constructors
    public DeliveryEvent() {}

    public DeliveryEvent(String eventType, Long deliveryId, Long orderId, String status) {
        this.eventType = eventType;
        this.deliveryId = deliveryId;
        this.orderId = orderId;
        this.status = status;
        this.timestamp = LocalDateTime.now();
    }

    // Getters and Setters
    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }

    public Long getDeliveryId() { return deliveryId; }
    public void setDeliveryId(Long deliveryId) { this.deliveryId = deliveryId; }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public Long getDeliveryAgentId() { return deliveryAgentId; }
    public void setDeliveryAgentId(Long deliveryAgentId) { this.deliveryAgentId = deliveryAgentId; }

    public String getDeliveryAgentName() { return deliveryAgentName; }
    public void setDeliveryAgentName(String deliveryAgentName) { this.deliveryAgentName = deliveryAgentName; }

    public String getDeliveryAgentPhone() { return deliveryAgentPhone; }
    public void setDeliveryAgentPhone(String deliveryAgentPhone) { this.deliveryAgentPhone = deliveryAgentPhone; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Double getCurrentLatitude() { return currentLatitude; }
    public void setCurrentLatitude(Double currentLatitude) { this.currentLatitude = currentLatitude; }

    public Double getCurrentLongitude() { return currentLongitude; }
    public void setCurrentLongitude(Double currentLongitude) { this.currentLongitude = currentLongitude; }

    public LocalDateTime getEstimatedDeliveryTime() { return estimatedDeliveryTime; }
    public void setEstimatedDeliveryTime(LocalDateTime estimatedDeliveryTime) { this.estimatedDeliveryTime = estimatedDeliveryTime; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    @Override
    public String toString() {
        return "DeliveryEvent{" +
                "eventType='" + eventType + '\'' +
                ", deliveryId=" + deliveryId +
                ", orderId=" + orderId +
                ", status='" + status + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}
