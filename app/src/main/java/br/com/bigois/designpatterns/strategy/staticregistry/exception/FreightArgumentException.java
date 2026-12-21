package br.com.bigois.designpatterns.strategy.staticregistry.exception;

import br.com.bigois.designpatterns.strategy.staticregistry.domain.FreightType;

import java.io.Serial;

public class FreightArgumentException extends IllegalArgumentException {
	@Serial
	private static final long serialVersionUID = 1L;

	public FreightArgumentException(FreightType type) {
		super("Unsupported freight type: " + type);
	}
}
