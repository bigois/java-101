package br.com.bigois.jpa.hibernate.repository;

import br.com.bigois.jpa.hibernate.domain.Book;
import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class BookDao {
	private EntityManager entityManager;

	public void save(Book entity) {
		entityManager.persist(entity);
	}
}
