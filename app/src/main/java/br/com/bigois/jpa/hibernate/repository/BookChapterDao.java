package br.com.bigois.jpa.hibernate.repository;

import br.com.bigois.jpa.hibernate.domain.BookChapter;
import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class BookChapterDao {
	private final EntityManager entityManager;

	public void save(BookChapter entity) {
		entityManager.persist(entity);
	}
}
