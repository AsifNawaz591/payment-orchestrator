package com.dev.payment_orchestrator.psp;

public interface PaymentProvider {
	String getProviderKey();

	PaymentProviderResult initiate(PaymentProviderContext context);

	PaymentProviderResult execute(PaymentProviderContext context);
}
