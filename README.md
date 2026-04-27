# stress-test

Spring Boot + JDK 21 virtual thread demo for practicing `wrk`.

## Run

```bash
./gradlew bootRun
```

The app listens on `http://localhost:8080`.

## Coupon Claim API

```bash
curl -X POST "http://localhost:8080/api/coupons/claim?userId=10001&couponId=coupon-2026&workMillis=100"
```

Response fields include:

- `claimed`: always `true`
- `requestedWorkMillis`: requested simulated business time
- `actualWorkMillis`: measured sleep time inside the endpoint
- `threadName`: request handling thread name
- `virtualThread`: whether the request ran on a JDK virtual thread

`workMillis` is optional. Defaults and limits are in `src/main/resources/application.properties`:

```properties
coupon.default-work-millis=100
coupon.max-work-millis=10000
```

## wrk Examples

Low latency baseline:

```bash
wrk -t4 -c200 -d30s "http://localhost:8080/api/coupons/claim?userId=10001&couponId=coupon-2026&workMillis=10" \
  -s scripts/post.lua
```

Blocking workload:

```bash
wrk -t8 -c1000 -d60s "http://localhost:8080/api/coupons/claim?userId=10001&couponId=coupon-2026&workMillis=100" \
  -s scripts/post.lua
```

Heavier blocking workload:

```bash
wrk -t8 -c2000 -d60s "http://localhost:8080/api/coupons/claim?userId=10001&couponId=coupon-2026&workMillis=500" \
  -s scripts/post.lua
```

## Compare Virtual Threads

Virtual threads are enabled by default:

```properties
spring.threads.virtual.enabled=true
```

Run with platform threads for comparison:

```bash
SPRING_THREADS_VIRTUAL_ENABLED=false ./gradlew bootRun
```

Run with virtual threads again:

```bash
SPRING_THREADS_VIRTUAL_ENABLED=true ./gradlew bootRun
```
