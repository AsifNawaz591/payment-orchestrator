package com.dev.payment_orchestrator.repository;

import com.dev.payment_orchestrator.domain.Payment;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, UUID> {
	Optional<Payment> findByProviderAndPspReference(String provider, String pspReference);
}
