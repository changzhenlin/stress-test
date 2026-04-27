package com.example.stresstest.coupon;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@Validated
@ConfigurationProperties(prefix = "coupon")
public record CouponProperties(
		@Min(0) @Max(60_000) long defaultWorkMillis,
		@Min(1) @Max(60_000) long maxWorkMillis) {
}
