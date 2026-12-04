package br.com.bigois.jpa.hibernate;

import br.com.bigois.jpa.hibernate.domain.Book;
import br.com.bigois.jpa.hibernate.domain.BookChapter;
import br.com.bigois.jpa.hibernate.domain.LiteraryGenre;
import br.com.bigois.jpa.hibernate.repository.BookChapterDao;
import br.com.bigois.jpa.hibernate.repository.BookDao;
import br.com.bigois.jpa.hibernate.util.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class HibernateApp {
	public static void main(String[] args) {
		// Create TRANSIENT Book entities
		Book book1 = new Book("1984", "George Orwell", LiteraryGenre.SCIENCE_FICTION);
		Book book2 = new Book("Pride and Prejudice", "Jane Austen", LiteraryGenre.ROMANCE);

		// Create an EntityManager with try-with-resources to ensure it is closed after use
		try (EntityManager entityManager = JpaUtil.getEntityManager()) {
			// Create DAOs for Book and BookChapter using the EntityManager
			BookDao bookDao = new BookDao(entityManager);
			BookChapterDao bookChapterDao = new BookChapterDao(entityManager);

			// Persist before beginning the transaction so Hibernate can defer the IDENTITY insert
			bookDao.save(book1);

			// Begin a transaction to persist the entities and manage their state
			EntityTransaction transaction = entityManager.getTransaction();
			transaction.begin();

			// Flush executes the INSERT and retrieves the ID while the transaction remains open
			System.out.println("Book ID before flush: " + book1.getId());
			entityManager.flush();
			Long bookId = book1.getId();
			System.out.println("Book ID after flush: " + bookId);

			// Reload by ID to verify the row is visible in the same transaction.
			entityManager.detach(book1);
			book1 = entityManager.find(Book.class, bookId);

			// Hibernate uses the Book association to populate the chapter's book_id foreign key
			bookChapterDao.save(new BookChapter("Chapter 1", book1));
			bookDao.save(book2);

			// Modify a MANAGED entity within the transaction
			book1.setGenre(LiteraryGenre.HORROR);

			// Commit the transaction to save the changes to the database
			transaction.commit();
		}

		// Modify an DETACHED entity after the EntityManager has been closed
		book1.setGenre(LiteraryGenre.HORROR);
	}
}
