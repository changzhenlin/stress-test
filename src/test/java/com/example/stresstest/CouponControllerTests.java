package com.example.stresstest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class CouponControllerTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void claimCouponSleepsForRequestedWorkMillis() throws Exception {
		long startedAt = System.nanoTime();

		mockMvc.perform(post("/api/coupons/claim")
				.param("userId", "10001")
				.param("couponId", "coupon-2026")
				.param("workMillis", "30"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.claimed", is(true)))
			.andExpect(jsonPath("$.userId", is("10001")))
			.andExpect(jsonPath("$.couponId", is("coupon-2026")))
			.andExpect(jsonPath("$.requestedWorkMillis", is(30)))
			.andExpect(jsonPath("$.actualWorkMillis").value(notNullValue()))
			.andExpect(jsonPath("$.threadName").value(notNullValue()))
			.andExpect(jsonPath("$.virtualThread").value(notNullValue()));

		long elapsedMillis = (System.nanoTime() - startedAt) / 1_000_000;
		assertThat(elapsedMillis).isGreaterThanOrEqualTo(25);
	}

	@Test
	void claimCouponRejectsWorkMillisAboveConfiguredMaximum() throws Exception {
		mockMvc.perform(post("/api/coupons/claim")
				.param("userId", "10001")
				.param("couponId", "coupon-2026")
				.param("workMillis", "60000"))
			.andExpect(status().isBadRequest());
	}
}
