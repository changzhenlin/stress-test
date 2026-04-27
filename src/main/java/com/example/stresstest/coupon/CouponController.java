package com.example.stresstest.coupon;

import java.time.Duration;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/**
 * 优惠券管理的REST控制器。
 * 提供带有可配置工作模拟的优惠券领取功能。
 */
@RestController
@RequestMapping("/api/coupons")
public class CouponController {

	private final CouponProperties properties;

	public CouponController(CouponProperties properties) {
		this.properties = properties;
	}

	/**
	 * 为指定用户领取优惠券，并模拟处理工作。
	 *
	 * @param userId 领取优惠券的用户标识
	 * @param couponId 要领取的优惠券标识
	 * @param workMillis 模拟处理时间（毫秒）；如果未提供，则使用配置中的默认值
	 * @return 包含领取状态、处理详情和线程信息的CouponClaimResponse对象
	 * @throws InterruptedException 当线程在休眠期间被中断时抛出
	 * @throws ResponseStatusException 当workMillis超出有效范围（0到maxWorkMillis）时抛出
	 */
	@PostMapping("/claim")
	public CouponClaimResponse claim(
			@RequestParam String userId,
			@RequestParam String couponId,
			@RequestParam(required = false) Long workMillis) throws InterruptedException {

// ... existing code ...

		// 验证workMillis参数是否在配置的范围内

// ... existing code ...

		long requestedWorkMillis = workMillis == null ? properties.defaultWorkMillis() : workMillis;
		if (requestedWorkMillis < 0 || requestedWorkMillis > properties.maxWorkMillis()) {
			throw new ResponseStatusException(
					HttpStatus.BAD_REQUEST,
					"workMillis must be between 0 and " + properties.maxWorkMillis());
		}

		// 测量模拟工作的实际处理时间

// ... existing code ...

		long startedAt = System.nanoTime();
		Thread.sleep(Duration.ofMillis(requestedWorkMillis));
		long actualWorkMillis = (System.nanoTime() - startedAt) / 1_000_000;
		Thread currentThread = Thread.currentThread();

		// 构建包含领取结果和线程执行详情的响应

// ... existing code ...

		return new CouponClaimResponse(
				true,
				userId,
				couponId,
				requestedWorkMillis,
				actualWorkMillis,
				currentThread.getName(),
				currentThread.isVirtual());
	}
}
