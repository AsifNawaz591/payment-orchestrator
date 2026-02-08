package com.dev.payment_orchestrator.repository;

import com.dev.payment_orchestrator.domain.TenantPspConfig;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TenantPspConfigRepository extends JpaRepository<TenantPspConfig, UUID> {
	Optional<TenantPspConfig> findByTenantIdAndProvider(String tenantId, String provider);
}
