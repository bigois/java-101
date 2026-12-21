package br.com.bigois.springboot;

import br.com.bigois.MainAppRunner;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

class SpringBootAppTest {
	@Test
	void shouldFailFastWithoutTouchingTheDatabaseWhenPasswordIsMissing() throws Exception {
		assumeTrue(getClass().getResource("SpringBootApp.class") != null,
				"SpringBootApp is part of the local course project excluded from Git");
		Class<?> appClass = Class.forName("br.com.bigois.springboot.SpringBootApp");
		int exitCode = MainAppRunner.runInNewProcess(appClass, "", null, Set.of("DB_PASSWORD"));

		assertNotEquals(0, exitCode);
	}
}
