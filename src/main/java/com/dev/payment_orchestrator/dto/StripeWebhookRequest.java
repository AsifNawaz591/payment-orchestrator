package com.dev.payment_orchestrator.dto;

import java.util.Map;

public record StripeWebhookRequest(String type, Map<String, Object> data) {
}
