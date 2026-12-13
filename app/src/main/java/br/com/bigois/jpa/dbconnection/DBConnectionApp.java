package br.com.bigois.jpa.dbconnection;

import br.com.bigois.jpa.dbconnection.bootstrap.DatabaseInitializer;
import br.com.bigois.jpa.dbconnection.dao.CourseDao;
import br.com.bigois.jpa.dbconnection.dao.LessonDao;
import br.com.bigois.jpa.dbconnection.domain.Course;
import br.com.bigois.jpa.dbconnection.domain.Lesson;
import br.com.bigois.jpa.dbconnection.factory.DBConnectionFactory;
import br.com.bigois.jpa.dbconnection.service.CourseService;
import br.com.bigois.jpa.dbconnection.service.LessonService;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
class DBConnectionApp {
	public static void main(String[] args) {
		DBConnectionFactory dbConnector = getDBConnectionFactory();

		try (Connection connection = dbConnector.getConnection()) {
			DatabaseInitializer.initializeDatabase(connection);

			// Create a CourseService instance with the CourseDao
			CourseService courseService = new CourseService(new CourseDao(connection));

			// Save the sample courses if they don't already exist
			List<Course> courses = saveCourses(courseService);

			// Update the title of the first course
			updateCourseTitle(courseService, courses.getFirst().getId());

			// Get all courses from the database
			listCourses(courseService);

			// Save the JDBC course and its three lessons in a single transaction
			saveCourseWithLessons(connection, courseService);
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
		System.out.println("> Sample courses saved successfully\n");
		return courses;
	}

	private static void updateCourseTitle(CourseService courseService, Long courseId) throws SQLException {
		courseService.updateTitleById(courseId, "Java 8 with new features");
		System.out.println("> Updated course\n");
	}

	private static void listCourses(CourseService courseService) throws SQLException, IOException {
		courseService.getAllCourses().forEach(System.out::println);
		System.out.println("> All courses currently in the database\n");
	}

	private static void saveCourseWithLessons(Connection connection, CourseService courseService) throws SQLException {
		// Store the current auto-commit mode to restore it later
		boolean autoCommit = connection.getAutoCommit();

		try {
			// Start a transaction by disabling auto-commit mode
			connection.setAutoCommit(false);

			// Create a new course and save it to the database
			Course jdbcCourse = new Course("Java JDBC");
			courseService.save(jdbcCourse);

			// Add three lessons to the course and save them to the database
			Long courseId = jdbcCourse.getId();
			LessonService lessonService = new LessonService(new LessonDao(connection));
			lessonService.saveAll(List.of(
					new Lesson("Connecting to MySQL", 1, courseId),
					new Lesson("Executing SQL with PreparedStatement", 2, courseId),
					new Lesson("Managing transactions", 3, courseId)
			));

			// Commit the transaction if all operations succeed
			connection.commit();

			// Restore auto-commit mode
			connection.setAutoCommit(autoCommit);
			System.out.println("> Created a new course with three lessons in protected transaction");
		} catch (SQLException e) {
			// Rollback the transaction if any operation fails
			connection.rollback();
			throw new SQLException(e);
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
}
