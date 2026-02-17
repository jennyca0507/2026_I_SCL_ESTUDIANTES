package com.mitocode.order.listener.driver.released;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mitocode.order.infraestructure.document.OrderDocument;
import com.mitocode.order.infraestructure.repository.OrderRepository;
import com.mitocode.order.listener.driver.released.event.DriverReleasedEvent;
import jakarta.ws.rs.NotFoundException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@AllArgsConstructor
public class DriverReleasedListener {

    private final OrderRepository orderRepository;
    private final ObjectMapper mapper;

    @KafkaListener(topics = "delivery.driver-released.v1", groupId = "delivery.driver-released.v1.group")
    public void handle(String message) {
        try {
            log.info("Updated Driver Released info from message: {}", message);
            DriverReleasedEvent event = mapper.readValue(message, DriverReleasedEvent.class);

            OrderDocument orderDocument = orderRepository.findById(event.getOrderId()).orElseThrow(() -> new NotFoundException("Order Not Found"));

            orderDocument.setDeliveryStatus(event.getStatus());

            orderRepository.save(orderDocument);
        } catch (Exception ex) {
            log.error("Error trying to process Driver Released Event", ex);
        }
    }
}
