package br.com.bigois.jpa.dbconnection.bootstrap;

import br.com.bigois.io.FileReaderService;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class DatabaseInitializer {
	public static void initializeDatabase(Connection connection) throws IOException, SQLException {
		List<String> statements = List.of(
				FileReaderService.readWithInputStream("sql/dbconnection/drop-lessons.sql"),
				FileReaderService.readWithInputStream("sql/dbconnection/drop-courses.sql"),
				FileReaderService.readWithInputStream("sql/dbconnection/create-courses.sql"),
				FileReaderService.readWithInputStream("sql/dbconnection/create-lessons.sql")
		);

		System.out.println("> Initializing database with the following SQL statements:");
		try (Statement statement = connection.createStatement()) {
			for (String sql : statements) {
				System.out.println(sql);
				statement.executeUpdate(sql);
			}
		}
	}
}
