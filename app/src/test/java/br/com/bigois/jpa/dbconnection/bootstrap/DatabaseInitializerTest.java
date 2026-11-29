package br.com.bigois.jpa.dbconnection.bootstrap;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.sql.DriverManager;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class DatabaseInitializerTest {

	@Test
	void shouldRecreateEmptyTablesWhenInitializedAgain() throws IOException, SQLException {
		try (var connection = DriverManager.getConnection("jdbc:h2:mem:;MODE=MySQL");
			 var statement = connection.createStatement()) {
			DatabaseInitializer.initializeDatabase(connection);
			assertEquals(1, statement.executeUpdate("INSERT INTO courses (id, title) VALUES (1, 'Java')"));
			assertEquals(1, statement.executeUpdate(
					"INSERT INTO lessons (title, position, course_id) VALUES ('JDBC', 1, 1)"));

			DatabaseInitializer.initializeDatabase(connection);

			try (var courses = statement.executeQuery("SELECT id FROM courses")) {
				assertFalse(courses.next(), "courses should be empty");
			}

			try (var lessons = statement.executeQuery("SELECT id FROM lessons")) {
				assertFalse(lessons.next(), "lessons should be empty");
			}
		}
	}
}
