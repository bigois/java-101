package br.com.bigois.jpa.derivedquery.entity;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter(AccessLevel.PRIVATE)
@AllArgsConstructor
public enum Gender {
	M("Male"),
	F("Female");

	private final String description;
}
