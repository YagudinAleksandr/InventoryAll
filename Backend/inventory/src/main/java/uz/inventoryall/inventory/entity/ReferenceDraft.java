package uz.inventoryall.inventory.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Map;

/**
 * References of objects
 */
@Getter
@Setter
@Entity
@Table(name = "reference_drafts")
public class ReferenceDraft extends EntityBase<Long> {

    /**
     * Name of object
     */
    @Column(name = "name", nullable = false)
    private String name;

    /**
     * Base icon
     */
    @Column(name = "icon", nullable = false)
    private String icon;

    /**
     * Color of icon
     */
    @Column(name = "color", nullable = false)
    private String color;

    /**
     * Base properties for references
     */
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "properties", nullable = false)
    private Map<String, Object> properties;
}
