package br.com.bigois.designpatterns.strategy.simple.strategy;

import java.math.BigDecimal;

public class PixPayment implements PaymentStrategy {
	@Override
	public BigDecimal calculate(BigDecimal amount) {
		return amount;
	}
}
