package com.domexa.property.controller;

import com.domexa.property.metrics.PropertyMetrics;
import com.domexa.property.model.Property;
import com.domexa.property.service.PropertyService;
import io.micrometer.tracing.Span;
import io.micrometer.tracing.Tracer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/properties")
public class PropertyController {

    private final PropertyService service;
    private final PropertyMetrics metrics;
    private final Tracer tracer;

    public PropertyController(PropertyService service, PropertyMetrics metrics, Tracer tracer) {
        this.service = service;
        this.metrics = metrics;
        this.tracer = tracer;
    }

    @GetMapping
    public List<Property> getAll() {
        Span span = tracer.nextSpan().name("propertyController.getAll").start();
        try (Tracer.SpanInScope ws = tracer.withSpan(span)) {
            return service.getAll();
        } finally {
            span.end();
        }
    }

    @PostMapping
    public Property create(@RequestBody Property property) {
        Span span = tracer.nextSpan().name("propertyController.create").start();
        try (Tracer.SpanInScope ws = tracer.withSpan(span)) {
            metrics.incrementCreated();
            return service.create(property);
        } finally {
            span.end();
        }
    }
}
