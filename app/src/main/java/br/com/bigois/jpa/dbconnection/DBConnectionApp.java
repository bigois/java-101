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

		try (Connection connection = dbConnector.getConnection()) {
			// Create a CourseService instance with the CourseDao
			CourseService courseService = new CourseService(new CourseDao(connection));

			// Save the sample courses if they don't already exist
			List<Course> courses = saveCourses(courseService);

			// Update the title of the first course
			updateCourseTitle(courseService, courses.getFirst().getId());

			// Get all courses from the database
			listCourses(courseService);
		} catch (SQLException e) {
			throw new RuntimeException("Error executing SQL", e);
		} catch (IOException e) {
			throw new RuntimeException("Error reading file", e);
		}
	}

	private static List<Course> saveCourses(CourseService courseService) throws SQLException {
		List<Course> courses = List.of(
				new Course("Java 8"),
				new Course("Java 11"),
				new Course("Java 17")
		);
		courseService.saveAll(courses);
		return courses;
	}

	private static void updateCourseTitle(CourseService courseService, Long courseId) throws SQLException {
		courseService.updateTitleById(courseId, "Java 8 with new features");
	}

	private static void listCourses(CourseService courseService) throws SQLException, IOException {
		System.out.println("Get all courses from the database:");
		courseService.getAllCourses().forEach(System.out::println);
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
}
