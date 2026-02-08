package com.dev.payment_orchestrator.dto;

public record PaymentResponse(PaymentDto payment, NextActionDto nextAction) {
}
