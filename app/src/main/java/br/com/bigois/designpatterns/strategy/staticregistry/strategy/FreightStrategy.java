package br.com.bigois.designpatterns.strategy.staticregistry.strategy;

import java.math.BigDecimal;

public interface FreightStrategy {
	BigDecimal calculate(BigDecimal weightInKg);
}
