package br.com.bigois.jpa.dbconnection;

import br.com.bigois.jpa.dbconnection.dao.CourseDao;
import br.com.bigois.jpa.dbconnection.domain.Course;
import br.com.bigois.jpa.dbconnection.factory.DBConnectionFactory;
import br.com.bigois.jpa.dbconnection.service.CourseService;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class DBConnectionApp {
	private DBConnectionApp() {
	}

	public static void main(String[] args) {
		DBConnectionFactory dbConnector = getDBConnectionFactory();
		List<Course> courses = getCourses();

		// Uses try-with-resources to automatically close the connection
		try (Connection connection = dbConnector.getConnection()) {
			CourseDao courseDao = new CourseDao(connection);
			CourseService courseService = new CourseService(courseDao);
			courseService.saveAll(courses);

			courseService.updateTitleById(8L, "Java 21 with new features");

			System.out.println("Get all courses from the database:");
			courseService.getAllCourses().forEach(System.out::println);
		} catch (SQLException e) {
			throw new RuntimeException("Error executing SQL", e);
		} catch (IOException e) {
			throw new RuntimeException("Error reading file", e);
		}
	}

	private static DBConnectionFactory getDBConnectionFactory() {
		String host = "127.0.0.1";
		String database = "alura";
		String user = "bigois";
		String port = "3306";
		String password = System.getenv("DB_PASSWORD");

		// Create a ConnectionFactory instance with the database connection parameters
		return new DBConnectionFactory(host, port, database, user, password);
	}

	private static List<Course> getCourses() {
		return List.of(
				new Course("Java 8"),
				new Course("Java 11"),
				new Course("Java 17")
		);
	}
}
