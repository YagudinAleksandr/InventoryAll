package uz.inventoryall.inventory.entity.enums;

/**
 * Status of Geo-object
 */
public enum ObjectStatus {
    /**
     * Pending status - its status show that a geo-object not verified
     */
    PENDING,

    /**
     * Geo-object verified and shows on map
     */
    ACTIVE,

    /**
     * Geo-object not active and not show on map
     */
    INACTIVE,

    /**
     * Geo-object deleted from system
     */
    DELETED
}
