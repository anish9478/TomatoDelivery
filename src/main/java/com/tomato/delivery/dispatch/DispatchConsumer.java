package com.tomato.delivery.dispatch;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import java.util.UUID;

@Component
public class DispatchConsumer {
 @KafkaListener(topics="order-ready", groupId="tomato-dispatch")
 public void dispatch(String orderId) {
  // Dispatch worker entry point. Production assignment logic must atomically reserve
  // both the order and rider capacity before publishing an offer.
  System.out.println("Dispatch requested for READY order: "+orderId);
 }
}
