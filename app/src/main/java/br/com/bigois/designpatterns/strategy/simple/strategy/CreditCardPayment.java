package br.com.bigois.designpatterns.strategy.simple.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CreditCardPayment implements PaymentStrategy {
	private static final BigDecimal TOTAL_MULTIPLIER = new BigDecimal("1.03");

	@Override
	public BigDecimal calculate(BigDecimal amount) {
		return amount.multiply(TOTAL_MULTIPLIER).setScale(2, RoundingMode.HALF_UP);
	}
}
