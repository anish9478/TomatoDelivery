package com.tomato.delivery.order;
import jakarta.persistence.*;
import java.util.UUID;
@Entity @Table(name="idempotency_keys", uniqueConstraints=@UniqueConstraint(columnNames="key_value"))
public class IdempotencyEntity {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="key_value", nullable=false) private String key;
 @Column(name="order_id", nullable=false) private UUID orderId;
 protected IdempotencyEntity(){}
 public IdempotencyEntity(String key, UUID orderId){this.key=key;this.orderId=orderId;}
 public UUID getOrderId(){return orderId;}
}
