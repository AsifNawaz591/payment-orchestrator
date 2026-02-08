package com.dev.payment_orchestrator.dto;

import java.util.Map;

public record ConfigurePspRequest(Map<String, Object> pspConfig) {
}
