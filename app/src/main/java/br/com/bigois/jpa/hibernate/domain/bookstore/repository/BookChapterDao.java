package br.com.bigois.jpa.hibernate.domain.bookstore.repository;

import br.com.bigois.jpa.hibernate.domain.bookstore.model.BookChapter;
import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class BookChapterDao {
	private final EntityManager entityManager;

	public void save(BookChapter entity) {
		entityManager.persist(entity);
	}
}
