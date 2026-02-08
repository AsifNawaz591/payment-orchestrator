package com.dev.payment_orchestrator.dto;

import java.util.Map;

public record PayPalWebhookRequest(String eventType, Map<String, Object> resource) {
}
