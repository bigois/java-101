package br.com.bigois.jpa.dbconnection.dao;

import br.com.bigois.io.FileReaderService;
import br.com.bigois.jpa.dbconnection.domain.Course;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class CourseDao {
	private final Connection connection;

	public void save(Course course) throws SQLException {
		// Use a PreparedStatement to build the SQL statement and prevent SQL injection
		try (PreparedStatement statement = connection.prepareStatement(
				"INSERT INTO courses (title) VALUES (?)", PreparedStatement.RETURN_GENERATED_KEYS)) {

			// Set the value for the parameter and execute the statement
			statement.setString(1, course.getTitle());
			statement.executeUpdate();

			// Retrieve the generated ID for the inserted course
			try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
				if (!generatedKeys.next()) {
					throw new SQLException("Creating course failed, no ID obtained");
				}
				course.setId(generatedKeys.getLong(1));
			}
		}
	}

	public Optional<Long> getCourseIdByTitle(String title) throws SQLException {
		String sql = "SELECT id FROM courses WHERE title = ?";

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, title);

			try (ResultSet resultSet = statement.executeQuery()) {
				if (resultSet.next()) {
					return Optional.of(resultSet.getLong("id"));
				} else {
					return Optional.empty(); // Course not found
				}
			}
		}
	}

	public List<Course> getAllCourses() throws SQLException, IOException {
		List<Course> courses = new ArrayList<>();
		String sql = FileReaderService.readWithInputStream("sql/get-all-courses.sql");

		try (PreparedStatement statement = connection.prepareStatement(sql);
			 ResultSet resultSet = statement.executeQuery()) {
			while (resultSet.next()) {
				courses.add(new Course(
						resultSet.getLong("id"),
						resultSet.getString("title")
				));
			}
		}

		return courses;
	}

	public void updateTitleById(Long id, String newTitle) throws SQLException {
		String sql = "UPDATE courses SET title = ? WHERE id = ?";

		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setString(1, newTitle);
			statement.setLong(2, id);
			statement.executeUpdate();
		}
	}
}
