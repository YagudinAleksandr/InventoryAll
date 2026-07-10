package uz.inventoryall.inventory.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.PrePersist;
import uz.inventoryall.inventory.entity.enums.OutboxEventStatus;
import uz.inventoryall.inventory.entity.enums.OutboxEventType;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

/**
 * Outbox entity for events
 */
public class OutboxEvent extends EntityBase<UUID> {

    /**
     * Entity reference
     */
    @Column(name = "entity_id", nullable = true)
    private String entityId;

    /**
     * Type of event {@link OutboxEventType}
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "event_type", nullable = false)
    private OutboxEventType eventType;

    /**
     * Event payload
     */
    @Column(name = "payload", nullable = false, columnDefinition = "jsonb")
    private Map<String, Object> payload;

    /**
     * Date of event creation
     */
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    /**
     * Status of event
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private OutboxEventStatus status;

    @PrePersist
    private void prePersist() {
        this.createdAt = Instant.now();
        this.status = OutboxEventStatus.PENDING;
    }
}
