package uz.inventoryall.inventory.entity.enums;

/**
 * Status of outbox event
 */
public enum OutboxEventStatus {
    /**
     * Event created and wait to send
     */
    PENDING,

    /**
     * Event processed successfully
     */
    PROCESSED,

    /**
     * Event failed
     */
    FAILED
}
