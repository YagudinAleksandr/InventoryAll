package uz.inventoryall.inventory.entity;

import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.Map;

/**
 * Entity for properties of Geo-object
 */
@Getter
@Setter
@Document(collection = "geo_object_properties")
public class GeoObjectProperties {
    /**
     * Identification number
     */
    @Id
    private String id;

    /**
     * Reference key for {@link GeoObject}
     */
    @Field("geoObjectId")
    private String geoObjectId;

    /**
     * Properties
     */
    @Field("properties")
    private Map<String, Object> properties;
}
