package com.tomato.delivery.rider;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "riders")
public class RiderEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private boolean active;

    @Column(nullable = false)
    private int maxActiveOrders;

    @Column(nullable = false)
    private int activeOrders;

    @Version
    private long version;

    protected RiderEntity() {}

    public RiderEntity(UUID id, int maxActiveOrders) {
        this.id = id;
        this.active = true;
        this.maxActiveOrders = maxActiveOrders;
        this.activeOrders = 0;
    }

    public UUID getId() {
        return id;
    }

    public boolean isActive() {
        return active;
    }

    public int getMaxActiveOrders() {
        return maxActiveOrders;
    }

    public int getActiveOrders() {
        return activeOrders;
    }

    public long getVersion() {
        return version;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void setActiveOrders(int activeOrders) {
        this.activeOrders = activeOrders;
    }
}
