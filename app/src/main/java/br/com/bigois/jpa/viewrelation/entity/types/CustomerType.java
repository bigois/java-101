package br.com.bigois.jpa.viewrelation.entity.types;

import lombok.AccessLevel;
import lombok.Getter;

@Getter(AccessLevel.PRIVATE)
public enum CustomerType {
	F("F = Pessoa Física"),
	J("J = Pessoa Jurídica");

	private final String description;

	CustomerType(String description) {
		this.description = description;
	}
}
