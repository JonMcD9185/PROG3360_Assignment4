package com.domexa.property.service;

import com.domexa.property.model.Property;
import io.micrometer.tracing.annotation.NewSpan;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PropertyService {

    private final Map<String, Property> properties = new HashMap<>();

    public PropertyService() {
        properties.put("P1", new Property("P1", "12 King St", "Alice", 1800));
        properties.put("P2", new Property("P2", "99 Queen St", "Bob", 2200));
    }

    @NewSpan("propertyService.getAll")
    public List<Property> getAll() {
        return new ArrayList<>(properties.values());
    }

    @NewSpan("propertyService.create")
    public Property create(Property property) {
        properties.put(property.getId(), property);
        return property;
    }
}
