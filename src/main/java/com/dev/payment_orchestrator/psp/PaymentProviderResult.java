package com.dev.payment_orchestrator.psp;

import com.dev.payment_orchestrator.domain.TransactionStatus;
import com.dev.payment_orchestrator.dto.NextActionDto;
import java.util.Map;

public record PaymentProviderResult(
		TransactionStatus transactionStatus,
		NextActionDto nextAction,
		Map<String, Object> pspData) {
}
