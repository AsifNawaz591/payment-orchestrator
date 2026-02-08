package com.dev.payment_orchestrator.dto;

import java.util.Map;

public record NextActionDto(String type, Map<String, Object> details) {
}
