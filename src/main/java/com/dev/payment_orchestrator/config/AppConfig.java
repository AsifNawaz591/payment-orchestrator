package com.dev.payment_orchestrator.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties({PaymentMethodProperties.class, MessagingProperties.class})
public class AppConfig {
}
