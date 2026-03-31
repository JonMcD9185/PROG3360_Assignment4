### End-to-end demo checklist

### 1. Start everything

- **Start observability stack**

  ```bash
  cd /Users/ryan/Desktop/PROG3360_Assignment4
  docker compose up -d
  ```

- **Start property service**

  ```bash
  cd property-service
  mvn spring-boot:run
  ```

---

### 2. Show basic microservice behavior

- **List seed properties**

  ```bash
  curl http://localhost:8081/properties
  ```

- **Create a new property (drives business metric)**

  ```bash
  curl -X POST http://localhost:8081/properties \
    -H "Content-Type: application/json" \
    -d '{"id":"P100","address":"1 Demo Way","owner":"Demo","rent":1999}'
  ```

Mention: shows REST endpoints + in-memory business logic.

---

### 3. Demonstrate Actuator + custom info

- **Health**

  ```bash
  curl http://localhost:8081/actuator/health
  ```

- **Info with custom metadata**

  ```bash
  curl http://localhost:8081/actuator/info
  ```

Call out: app name, description, version, team, environment.

---

### 4. Demonstrate metrics & custom business metric

- **List metrics**

  ```bash
  curl http://localhost:8081/actuator/metrics
  ```

- **Show custom metric value**

  ```bash
  curl http://localhost:8081/actuator/metrics/domexa.property.created.count
  ```

Explain: value increases each time you POST `/properties`.

- **Show Prometheus-formatted metrics**

  ```bash
  curl http://localhost:8081/actuator/prometheus | head
  ```

Mention: includes JVM (`jvm_*`), HTTP (`http_server_requests_seconds_*`), and custom `domexa_property_created_count`.

---

### 5. Show Prometheus scraping the service

- Open Prometheus UI: `http://localhost:9090`

In **Graph** tab:

- Run query: `up{job="property-service"}` -> shows target is up.
- Run query: `jvm_memory_used_bytes` -> JVM metrics.
- Run query: `http_server_requests_seconds_count` -> HTTP metrics.
- Run query: `domexa_property_created_count` -> business metric.

---

### 6. Show Grafana dashboards

- Open Grafana: `http://localhost:3000` (login `admin` / `admin`).
- Go to **Dashboards -> Browse -> Domexa** folder and open:

  - **`Domexa JVM Performance`**
    - Show memory and CPU panels while hitting `/properties`.

  - **`Domexa HTTP Traffic`**
    - Re-run some `curl` calls and show:
      - Throughput panel changes.
      - P95 latency panel.
      - Error-rate panel (you can generate a 404 by calling a bad path if you want errors).

  - **`Domexa Custom Business Metrics`**
    - Show `domexa_property_created_count` increasing as you POST new properties.

  - **`Domexa Service Overview`**
    - Show combined view: traffic, latency, JVM memory, business KPI.

---

### 7. Demonstrate distributed tracing in Zipkin

- Open Zipkin: `http://localhost:9411`

Generate a few calls:

```bash
curl http://localhost:8081/properties
curl -X POST http://localhost:8081/properties \
  -H "Content-Type: application/json" \
  -d '{"id":"P200","address":"2 Trace St","owner":"Trace","rent":2300}'
```

Then in Zipkin UI:

- In **Search**, set `Service Name` to `property-service` and search.
- Pick a recent trace.
- Show:
  - **Trace ID**.
  - Multiple **spans** (e.g., `http get /properties`, `propertyController.getAll`).
  - **Latency per span** (latency breakdown across controller/service).

Mention: this is your distributed tracing story.

---

### 8. (Optional) Simple "load spike" demo without tools

To roughly illustrate behavior under heavier traffic:

```bash
for i in {1..20}; do \
  curl -s http://localhost:8081/properties > /dev/null; \
done
```

Then quickly:

- In **Prometheus/Grafana**: show increased RPS and any latency changes.
- In **Zipkin**: show many traces in the time window.

---

### 9. Wrap-up talking points

As you present, explicitly tie back to requirements:

- Microservice endpoints + logic (`/properties`).
- Actuator endpoints + `/info` metadata.
- Custom Micrometer metric and its visualization.
- Prometheus scraping and queries.
- Grafana dashboards (JVM, HTTP, business, overview).
- Zipkin traces with IDs, spans, and latency breakdown.
