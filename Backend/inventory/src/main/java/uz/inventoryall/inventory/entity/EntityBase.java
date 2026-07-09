package uz.inventoryall.inventory.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

/**
 * Base entity for PostgreSQL
 *
 * @param <T> type of ID
 */
@Getter
@Setter
@MappedSuperclass
public abstract class EntityBase<T> {

    /**
     * Identification number
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private T id;

    /**
     * Date of creation
     */
    @Column(name = "created_at", nullable = false)
    @Setter(AccessLevel.NONE)
    private Instant createdAt;

    /**
     * Date of update
     */
    @Column(name = "updated_at", nullable = true)
    @Setter(AccessLevel.NONE)
    private Instant updatedAt;

    @PrePersist
    private void prePersist() {
        this.createdAt = Instant.now();
    }

    @PreUpdate
    private void preUpdate() {
        this.updatedAt = Instant.now();
    }
}
