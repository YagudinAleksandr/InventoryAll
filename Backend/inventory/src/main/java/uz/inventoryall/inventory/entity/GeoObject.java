package uz.inventoryall.inventory.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.locationtech.jts.geom.Geometry;
import uz.inventoryall.inventory.entity.enums.ObjectStatus;
import uz.inventoryall.inventory.entity.enums.ObjectType;

import java.util.UUID;

/**
 * Geo-object entity
 */
@Getter
@Setter
@Entity
@Table(name = "geo_objects")
public class GeoObject extends EntityBase<UUID> {

    /**
     * Type of Geo-object {@link ObjectType}
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private ObjectType type;

    /**
     * Status of Geo-object {@link ObjectStatus}
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ObjectStatus status;

    /**
     * Name of Geo-object
     */
    @Column(name = "name", nullable = false)
    private String name;

    /**
     * Geo coordinates of Geo-object
     */
    @Column(name = "geometry")
    private Geometry geometry;
}
