package com.tomato.delivery.order;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.kafka.core.KafkaTemplate;
import java.math.BigDecimal;
import java.util.UUID;

@Service
public class OrderService {
 private final OrderRepository orders; private final IdempotencyRepository keys; private final KafkaTemplate<String,String> kafka;
 public OrderService(OrderRepository orders, IdempotencyRepository keys, KafkaTemplate<String,String> kafka){this.orders=orders;this.keys=keys;this.kafka=kafka;}
 @Transactional
 public OrderEntity create(String key, UUID customer, UUID restaurant, BigDecimal total){
  if(key==null || key.isBlank()) throw new IllegalArgumentException("Idempotency-Key header is required");
  if(total==null || total.signum()<=0) throw new IllegalArgumentException("total must be positive");
  var existing=keys.findByKey(key);
  if(existing.isPresent()) return orders.findById(existing.get().getOrderId()).orElseThrow();
  var order=orders.save(new OrderEntity(customer,restaurant,total));
  keys.save(new IdempotencyEntity(key,order.getId()));
  return order;
 }
 @Transactional
 public OrderEntity changeStatus(UUID id, OrderStatus next){
  var order=orders.findById(id).orElseThrow(()->new IllegalArgumentException("Order not found"));
  var current=order.getStatus();
  boolean legal = (current==OrderStatus.PLACED && next==OrderStatus.ACCEPTED)
      || (current==OrderStatus.ACCEPTED && next==OrderStatus.READY)
      || (current==OrderStatus.READY && next==OrderStatus.PICKED_UP)
      || (current==OrderStatus.PICKED_UP && next==OrderStatus.DELIVERED)
      || ((current==OrderStatus.PLACED || current==OrderStatus.ACCEPTED) && next==OrderStatus.CANCELLED);
  if(!legal) throw new IllegalStateException("Illegal order transition: "+current+" -> "+next);
  order.setStatus(next);
  if(next==OrderStatus.READY) kafka.send("order-ready", id.toString());
  return order;
 }
 public OrderEntity get(UUID id){return orders.findById(id).orElseThrow(()->new IllegalArgumentException("Order not found"));}
}

