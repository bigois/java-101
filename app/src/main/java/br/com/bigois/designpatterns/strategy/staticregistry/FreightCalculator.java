package br.com.bigois.designpatterns.strategy.staticregistry;

import br.com.bigois.designpatterns.strategy.staticregistry.domain.FreightType;
import br.com.bigois.designpatterns.strategy.staticregistry.exception.FreightArgumentException;
import br.com.bigois.designpatterns.strategy.staticregistry.strategy.ExpressFreight;
import br.com.bigois.designpatterns.strategy.staticregistry.strategy.FreightStrategy;
import br.com.bigois.designpatterns.strategy.staticregistry.strategy.StandardFreight;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.Map;

public class FreightCalculator {
	private final Map<FreightType, FreightStrategy> strategies = new EnumMap<>(FreightType.class);

	public FreightCalculator() {
		strategies.put(FreightType.STANDARD, new StandardFreight());
		strategies.put(FreightType.EXPRESS, new ExpressFreight());
	}

	public BigDecimal calculate(FreightType type, BigDecimal weightInKg) {
		FreightStrategy strategy = strategies.get(type);
		if (strategy == null) {
			throw new FreightArgumentException(type);
		}

		return strategy.calculate(weightInKg);
	}
}
