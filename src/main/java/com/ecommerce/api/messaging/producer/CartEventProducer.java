package com.ecommerce.api.messaging.producer;

import com.ecommerce.api.messaging.events.cart.CartEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class CartEventProducer {

  private static final String CART_EVENTS_TOPIC = "cart-events";

  private final KafkaTemplate<String, Object> kafkaTemplate;

  public void publishCartEvent(CartEvent event) {
    log.info(
        "Publishing cart event: {} for cart: {}", event.getEventType(), event.getCartId());

    kafkaTemplate
        .send(CART_EVENTS_TOPIC, event.getCartId().toString(), event)
        .whenComplete(
            (result, ex) -> {
              if (ex != null) {
                log.error("Failed to publish cart event: {}", event, ex);
              } else {
                log.debug("Successfully published cart event: {}", event.getEventType());
              }
            });
  }
}
