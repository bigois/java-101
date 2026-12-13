package br.com.bigois.jpa.dbconnection.service;

import br.com.bigois.jpa.dbconnection.dao.LessonDao;
import br.com.bigois.jpa.dbconnection.domain.Lesson;
import lombok.RequiredArgsConstructor;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class LessonService {
	private final LessonDao lessonDao;

	private void save(Lesson lesson) throws SQLException {
		Optional<Long> lessonId = lessonDao.getLessonIdByCourseIdAndTitle(lesson.getCourseId(), lesson.getTitle());
		if (lessonId.isPresent()) {
			lesson.setId(lessonId.get());
			System.out.println("Lesson already exists with ID " + lesson.getId());
		} else {
			lessonDao.save(lesson);
			System.out.println("Saved lesson: " + lesson);
		}
	}

	public void saveAll(List<Lesson> lessons) throws SQLException {
		for (Lesson lesson : lessons) {
			save(lesson);
		}
	}
}
