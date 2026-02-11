package com.foodDelivery.kafka;

import com.foodDelivery.config.KafkaTopicConfig;
import com.foodDelivery.dto.DeliveryRequest;
import com.foodDelivery.dto.DeliveryResponse;
import com.foodDelivery.entity.Delivery;
import com.foodDelivery.event.OrderEvent;
import com.foodDelivery.service.DeliveryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderEventConsumer {

    private static final Logger logger = LoggerFactory.getLogger(OrderEventConsumer.class);

    private final DeliveryService deliveryService;

    public OrderEventConsumer(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    @KafkaListener(topics = KafkaTopicConfig.ORDER_EVENTS_TOPIC, groupId = "${spring.kafka.consumer.group-id}")
    public void consumeOrderEvent(OrderEvent orderEvent) {
        logger.info("Received order event: {}", orderEvent);

        try {
            switch (orderEvent.getEventType()) {
                case "ORDER_CREATED":
                    handleOrderCreated(orderEvent);
                    break;
                case "ORDER_READY_FOR_PICKUP":
                    handleOrderReadyForPickup(orderEvent);
                    break;
                case "ORDER_CANCELLED":
                    handleOrderCancelled(orderEvent);
                    break;
                default:
                    logger.warn("Unknown event type: {}", orderEvent.getEventType());
            }
        } catch (Exception e) {
            logger.error("Error processing order event: {}", e.getMessage(), e);
        }
    }

    private void handleOrderCreated(OrderEvent orderEvent) {
        logger.info("Handling ORDER_CREATED event for orderId: {}", orderEvent.getOrderId());
        
        DeliveryRequest deliveryRequest = new DeliveryRequest();
        deliveryRequest.setOrderId(orderEvent.getOrderId());
        deliveryRequest.setRestaurantId(orderEvent.getRestaurantId());
        deliveryRequest.setCustomerId(orderEvent.getCustomerId());
        deliveryRequest.setPickupAddress(orderEvent.getPickupAddress());
        deliveryRequest.setPickupLatitude(orderEvent.getPickupLatitude());
        deliveryRequest.setPickupLongitude(orderEvent.getPickupLongitude());
        deliveryRequest.setDeliveryAddress(orderEvent.getDeliveryAddress());
        deliveryRequest.setDeliveryLatitude(orderEvent.getDeliveryLatitude());
        deliveryRequest.setDeliveryLongitude(orderEvent.getDeliveryLongitude());
        deliveryRequest.setDeliveryInstructions(orderEvent.getDeliveryInstructions());
        deliveryRequest.setDeliveryFee(orderEvent.getDeliveryFee());

        DeliveryResponse delivery = deliveryService.createDelivery(deliveryRequest);
        logger.info("Delivery created successfully: deliveryId={}", delivery.getId());
    }

    private void handleOrderReadyForPickup(OrderEvent orderEvent) {
        logger.info("Handling ORDER_READY_FOR_PICKUP event for orderId: {}", orderEvent.getOrderId());
        // Logic to notify delivery agent
        // Auto-assign delivery agent if configured
    }

    private void handleOrderCancelled(OrderEvent orderEvent) {
        logger.info("Handling ORDER_CANCELLED event for orderId: {}", orderEvent.getOrderId());
        
        try {
            DeliveryResponse delivery = deliveryService.getDeliveryByOrderId(orderEvent.getOrderId());
            deliveryService.updateDeliveryStatus(
                delivery.getId(), 
                Delivery.DeliveryStatus.CANCELLED, 
                "Order cancelled by customer/restaurant"
            );
            logger.info("Delivery cancelled successfully: deliveryId={}", delivery.getId());
        } catch (Exception e) {
            logger.error("Error cancelling delivery: {}", e.getMessage());
        }
    }
}
