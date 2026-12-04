package br.com.bigois.jpa.hibernate;

import br.com.bigois.jpa.hibernate.domain.Book;
import br.com.bigois.jpa.hibernate.domain.LiteraryGenre;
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
			// Begin a transaction
			EntityTransaction transaction = entityManager.getTransaction();
			transaction.begin();

			// Create a BookDao instance with the EntityManager
			BookDao bookDao = new BookDao(entityManager);

			// Persist entities and turn them into MANAGED state using BookDao
			bookDao.save(book1);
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
