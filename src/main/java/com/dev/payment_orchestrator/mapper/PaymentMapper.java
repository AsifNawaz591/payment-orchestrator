package com.dev.payment_orchestrator.mapper;

import com.dev.payment_orchestrator.domain.Payment;
import com.dev.payment_orchestrator.domain.PaymentTransaction;
import com.dev.payment_orchestrator.dto.NextActionDto;
import com.dev.payment_orchestrator.dto.PaymentDto;
import com.dev.payment_orchestrator.dto.TransactionDto;
import com.dev.payment_orchestrator.service.JsonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentMapper {
	private final JsonService jsonService;

	public PaymentDto toDto(Payment payment) {
		return new PaymentDto(
				payment.getId().toString(),
				payment.getStatus().name(),
				payment.getPaymentMethodId(),
				payment.getTenantId(),
				payment.isRecurring(),
				jsonService.toMap(payment.getPurchaseOrder()),
				jsonService.toMap(payment.getBillingInfo()),
				jsonService.toMap(payment.getShippingInfo()),
				jsonService.toMap(payment.getExtra()),
				payment.getCreatedAt());
	}

	public NextActionDto toNextAction(Payment payment) {
		if (payment.getNextActionType() == null) {
			return null;
		}
		return new NextActionDto(
				payment.getNextActionType(),
				jsonService.toMap(payment.getNextActionDetails()));
	}

	public TransactionDto toDto(PaymentTransaction transaction) {
		return new TransactionDto(
				transaction.getId().toString(),
				transaction.getPaymentId().toString(),
				transaction.getStatus().name(),
				jsonService.toMap(transaction.getPspData()),
				transaction.getCreatedAt());
	}
}
