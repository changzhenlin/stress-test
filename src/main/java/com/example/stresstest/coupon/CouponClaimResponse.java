package com.example.stresstest.coupon;

public record CouponClaimResponse(
		boolean claimed,
		String userId,
		String couponId,
		long requestedWorkMillis,
		long actualWorkMillis,
		String threadName,
		boolean virtualThread) {
}
