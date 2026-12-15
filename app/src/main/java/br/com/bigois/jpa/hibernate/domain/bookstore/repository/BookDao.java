package br.com.bigois.jpa.hibernate.domain.bookstore.repository;

import br.com.bigois.jpa.hibernate.domain.bookstore.model.Book;
import br.com.bigois.jpa.hibernate.domain.bookstore.model.LiteraryGenre;
import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
public class BookDao {
	private final EntityManager entityManager;

	private List<Book> findAll() {
		return entityManager
				.createQuery("SELECT b FROM Book b", Book.class)
				.getResultList();
	}

	public Optional<Book> findById(Long id) {
		return Optional.ofNullable(entityManager.find(Book.class, id));
	}

	public List<Book> findByLiteraryGenre(LiteraryGenre genre) {
		return entityManager
				.createNamedQuery("Book.findByLiteraryGenre", Book.class)
				.setParameter("genre", genre)
				.getResultList();
	}

	private String findTitleById(Long id) {
		return entityManager
				.createQuery("SELECT b.title FROM Book b WHERE b.id = :id", String.class)
				.setParameter("id", id)
				.getSingleResult();
	}

	public void save(Book entity) {
		entityManager.persist(entity);
	}

	// Return the managed instance so callers can keep modifying it
	private Book update(Book entity) {
		return entityManager.merge(entity);
	}

	// Delete the entity after ensuring it is managed
	private void delete(Book entity) {
		entity = update(entity);
		entityManager.remove(entity);
	}

	public List<Book> findAllBook() {
		return entityManager
				.createQuery("SELECT b FROM Book b JOIN FETCH b.chapters", Book.class)
				.getResultList();
	}
}
