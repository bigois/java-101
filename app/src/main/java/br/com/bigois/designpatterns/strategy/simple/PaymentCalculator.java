package br.com.bigois.designpatterns.strategy.simple;

import br.com.bigois.designpatterns.strategy.simple.strategy.PaymentStrategy;

import java.math.BigDecimal;

public class PaymentCalculator {
	private final PaymentStrategy strategy;

	public PaymentCalculator(PaymentStrategy strategy) {
		this.strategy = strategy;
	}

	public BigDecimal calculate(BigDecimal amount) {
		return strategy.calculate(amount);
	}
}
