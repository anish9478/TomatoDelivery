package com.tomato.delivery.order;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name="orders", indexes = @Index(name="idx_orders_status", columnList="status"))
public class OrderEntity {
    @Id private UUID id;
    @Column(nullable=false) private UUID customerId;
    @Column(nullable=false) private UUID restaurantId;
    @Column(nullable=false, precision=12, scale=2) private BigDecimal total;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private OrderStatus status;
    private UUID assignedRiderId;
    private Instant createdAt;
    @Version private long version;
    protected OrderEntity() {}
    public OrderEntity(UUID customerId, UUID restaurantId, BigDecimal total) {
        this.id=UUID.randomUUID(); this.customerId=customerId; this.restaurantId=restaurantId;
        this.total=total; this.status=OrderStatus.PLACED; this.createdAt=Instant.now();
    }
    public UUID getId(){return id;} public UUID getCustomerId(){return customerId;}
    public UUID getRestaurantId(){return restaurantId;} public BigDecimal getTotal(){return total;}
    public OrderStatus getStatus(){return status;} public UUID getAssignedRiderId(){return assignedRiderId;}
    public void setStatus(OrderStatus s){this.status=s;} public void setAssignedRiderId(UUID id){this.assignedRiderId=id;}
}
