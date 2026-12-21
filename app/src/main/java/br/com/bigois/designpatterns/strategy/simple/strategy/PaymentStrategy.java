package br.com.bigois.designpatterns.strategy.simple.strategy;

import java.math.BigDecimal;

public interface PaymentStrategy {
	BigDecimal calculate(BigDecimal amount);
}
