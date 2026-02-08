package com.dev.payment_orchestrator.psp;

import com.dev.payment_orchestrator.domain.Payment;
import java.util.Map;

public record PaymentProviderContext(
		Payment payment,
		Map<String, Object> tenantConfig,
		Map<String, Object> requestData) {
}
