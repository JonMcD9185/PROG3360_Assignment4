# Domexa Property Service Observability

This project implements full observability for a Spring Boot microservice (`property-service`) using:
- Spring Boot Actuator + Micrometer metrics
- Prometheus scraping
- Grafana dashboards
- Micrometer Tracing + Zipkin

## Project layout

- `property-service/` - Spring Boot microservice
- `docker-compose.yml` - Prometheus, Grafana, Zipkin stack
- `observability/prometheus/prometheus.yml` - scrape configuration
- `observability/grafana/provisioning/` - auto provisioning for datasource + dashboards
- `observability/grafana/dashboards/` - required dashboard JSON exports

## Prerequisites

- Java 17+
- Maven 3.9+
- Docker Desktop (or Docker Engine with Compose)

## Run the stack

1. Start observability tools:

```bash
docker compose up -d
```

2. Start the microservice:

```bash
cd property-service
mvn spring-boot:run
```

## Service endpoints

- `GET /properties`
- `POST /properties`
- `GET /actuator/health`
- `GET /actuator/info`
- `GET /actuator/metrics`
- `GET /actuator/prometheus`

Server runs on `http://localhost:8081`.

## Generate sample traffic

```bash
curl -s http://localhost:8081/properties
curl -s -X POST http://localhost:8081/properties \
  -H "Content-Type: application/json" \
  -d '{"id":"P9","address":"200 Main St","owner":"Eve","rent":2500}'
```

## Observability UIs

- Prometheus: http://localhost:9090
- Grafana: http://localhost:3000 (admin/admin)
- Zipkin: http://localhost:9411

## Required rubric mapping

### 1) Microservice setup

- Implemented under `property-service/src/main/java/com/domexa/property/`
- REST endpoints in `controller/PropertyController.java`
- Basic business logic in `service/PropertyService.java`

### 2) Spring Boot Actuator

- Enabled and exposed in `property-service/src/main/resources/application.yml`:
  - `health`, `info`, `metrics`, `prometheus`
- Custom `/info` metadata:
  - app name, description, version, team, environment
- Custom business metric:
  - `domexa.property.created.count` in `metrics/PropertyMetrics.java`

### 3) Prometheus integration

- Scrape config in `observability/prometheus/prometheus.yml`
- Scrapes `http://host.docker.internal:8081/actuator/prometheus`
- Verified metric families:
  - JVM: `jvm_memory_used_bytes`
  - HTTP: `http_server_requests_seconds_count`
  - Business: `domexa_property_created_count`

### 4) Grafana dashboards

Dashboard JSON files created under `observability/grafana/dashboards/`:
- `jvm-performance.json`
- `http-traffic.json`
- `custom-business-metrics.json`
- `service-overview.json`

### 5) Distributed tracing with Zipkin

- Tracing libs configured in `property-service/pom.xml`
- Zipkin exporter + sampling configured in `application.yml`
- Trace IDs and spans observable in Zipkin
- Added controller spans (`propertyController.getAll`, `propertyController.create`) for latency breakdown

## Verification checklist

- [x] Service starts on port 8081
- [x] `/actuator/health` returns `UP`
- [x] `/actuator/info` returns custom metadata
- [x] `/actuator/metrics/domexa.property.created.count` returns custom counter
- [x] Prometheus target health is `up`
- [x] Grafana auto-loads Domexa dashboards from provisioning
- [x] Zipkin displays traces for `/properties` requests with multiple spans

## Stop services

```bash
docker compose down
```
