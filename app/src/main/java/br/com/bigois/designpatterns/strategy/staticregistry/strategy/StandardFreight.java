package br.com.bigois.designpatterns.strategy.staticregistry.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class StandardFreight implements FreightStrategy {
	private static final BigDecimal RATE_PER_KG = new BigDecimal("5.00");

	@Override
	public BigDecimal calculate(BigDecimal weightInKg) {
		return weightInKg.multiply(RATE_PER_KG).setScale(2, RoundingMode.HALF_UP);
	}
}
