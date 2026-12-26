package com.tomato.delivery.order;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.UUID;

@RestController @RequestMapping("/api/orders")
public class OrderController {
 private final OrderService service;
 public OrderController(OrderService service){this.service=service;}
 public record CreateOrder(@NotNull UUID customer_id,@NotNull UUID restaurant_id,@NotNull @DecimalMin("0.01") BigDecimal total){}
 public record StatusRequest(@NotNull OrderStatus status){}
 @PostMapping public OrderResponse create(@RequestHeader("Idempotency-Key") String key,@Valid @RequestBody CreateOrder r){
  return OrderResponse.from(service.create(key,r.customer_id(),r.restaurant_id(),r.total()));
 }
 @PostMapping("/{id}/status") public OrderResponse status(@PathVariable UUID id,@Valid @RequestBody StatusRequest r){
  return OrderResponse.from(service.changeStatus(id,r.status()));
 }
 @GetMapping("/{id}") public OrderResponse get(@PathVariable UUID id){return OrderResponse.from(service.get(id));}
 public record OrderResponse(UUID id,String status,BigDecimal total,UUID assigned_rider_id){
  static OrderResponse from(OrderEntity e){return new OrderResponse(e.getId(),e.getStatus().name(),e.getTotal(),e.getAssignedRiderId());}
 }
}
