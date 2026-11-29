package br.com.bigois.jpa.dbconnection.dao;

import br.com.bigois.jpa.dbconnection.domain.Lesson;
import lombok.RequiredArgsConstructor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

@RequiredArgsConstructor
public class LessonDao {
	private final Connection connection;

	public void save(Lesson lesson) throws SQLException {
		String sql = "INSERT INTO lessons (title, position, course_id) VALUES (?, ?, ?)";
		try (PreparedStatement statement = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
			statement.setString(1, lesson.getTitle());
			statement.setInt(2, lesson.getPosition());
			statement.setLong(3, lesson.getCourseId());
			statement.executeUpdate();

			try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
				if (!generatedKeys.next()) {
					throw new SQLException("Creating lesson failed, no ID obtained");
				}
				lesson.setId(generatedKeys.getLong(1));
			}
		}
	}

	public Optional<Long> getLessonIdByCourseIdAndTitle(Long courseId, String title) throws SQLException {
		String sql = "SELECT id FROM lessons WHERE course_id = ? AND title = ? ORDER BY id LIMIT 1";
		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setLong(1, courseId);
			statement.setString(2, title);
			try (ResultSet resultSet = statement.executeQuery()) {
				if (resultSet.next()) {
					return Optional.of(resultSet.getLong("id"));
				}
				return Optional.empty();
			}
		}
	}
}
