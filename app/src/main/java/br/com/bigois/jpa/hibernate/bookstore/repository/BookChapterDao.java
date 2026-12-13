package br.com.bigois.jpa.hibernate.bookstore.repository;

import br.com.bigois.jpa.hibernate.bookstore.domain.BookChapter;
import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class BookChapterDao {
	private final EntityManager entityManager;

	public void save(BookChapter entity) {
		entityManager.persist(entity);
	}
}
