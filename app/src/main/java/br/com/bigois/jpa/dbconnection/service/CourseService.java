package br.com.bigois.jpa.dbconnection.service;

import br.com.bigois.jpa.dbconnection.dao.CourseDao;
import br.com.bigois.jpa.dbconnection.domain.Course;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class CourseService {
	private final CourseDao courseDao;

	public void save(Course course) throws SQLException {
		Optional<Long> courseId = courseDao.getCourseIdByTitle(course.getTitle());
		if (courseId.isPresent()) {
			course.setId(courseId.get());
			System.out.println("Course already exists: " + course);
		} else {
			courseDao.save(course);
			System.out.println("Saved course: " + course);
		}
	}

	public void saveAll(List<Course> courses) throws SQLException {
		for (Course course : courses) {
			save(course);
		}
	}

	public List<Course> getAllCourses() throws SQLException, IOException {
		return courseDao.getAllCourses();
	}

	public void updateTitleById(Long id, String newTitle) throws SQLException {
		courseDao.updateTitleById(id, newTitle);
		System.out.println("Updated course title for ID " + id + " to: " + newTitle);
	}
}
