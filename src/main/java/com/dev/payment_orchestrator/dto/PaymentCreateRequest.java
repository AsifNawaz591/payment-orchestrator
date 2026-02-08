package com.dev.payment_orchestrator.dto;

import java.util.Map;

public record PaymentCreateRequest(
		String paymentMethodId,
		Map<String, Object> purchaseOrder,
		boolean recurring,
		Map<String, Object> billingInfo,
		Map<String, Object> shippingInfo,
		Map<String, Object> extra) {
}
