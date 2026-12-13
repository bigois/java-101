package br.com.bigois.jpa.hibernate;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class HibernateAppTest {
	@Test
	void shouldRunMain() {
		assertDoesNotThrow(() -> HibernateApp.main(new String[0]));
	}
}
