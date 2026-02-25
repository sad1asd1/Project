# AGENTS.md

## Cursor Cloud specific instructions

### Project overview

ZShop is a Spring Cloud Alibaba microservices e-commerce platform (early stage). Only two modules exist so far:

- `zshop-common` — shared library (JWT, exception handling, API response wrappers, OpenAPI config)
- `registry-service` — placeholder for Nacos service registry (no Java code, uses external Nacos)

The parent POM declares 7 additional modules (`gateway-service`, `user-service`, `product-service`, `order-service`, `inventory-service`, `payment-service`, `monitor-service`) that **do not exist yet**. This means `mvn install` from the root will fail.

### Build commands

The parent POM references non-existent modules, so you **cannot** run a recursive build from root. Instead:

```bash
# 1. Install parent POM (non-recursive, skips missing modules)
mvn install -N

# 2. Build zshop-common
cd zshop-common && mvn clean install

# 3. Build registry-service (empty JAR, no code)
cd registry-service && mvn clean install
```

### Requirements

- **JDK 17** — the project uses `maven.compiler.source=17`. JDK 21 (Ubuntu default) will not work; set `JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64`.
- **Maven 3.8+** — installed via `sudo apt-get install -y maven`.

### Tests

No test sources exist in the project currently. `mvn test` reports "No tests to run."

### Infrastructure (for future microservices)

When runnable services are added, they will require: Nacos (port 8848/9848), MySQL 8.0, Redis, and Kafka. See `registry-service/README.md` for Nacos Docker instructions.
