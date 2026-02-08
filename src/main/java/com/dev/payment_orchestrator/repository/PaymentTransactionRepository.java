package com.dev.payment_orchestrator.repository;

import com.dev.payment_orchestrator.domain.PaymentTransaction;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentTransactionRepository extends JpaRepository<PaymentTransaction, UUID> {
	Optional<PaymentTransaction> findTopByPaymentIdOrderByCreatedAtDesc(UUID paymentId);
}
