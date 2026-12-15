package br.com.bigois.jpa.hibernate.demo;

import br.com.bigois.jpa.hibernate.domain.bookstore.model.Book;
import br.com.bigois.jpa.hibernate.domain.bookstore.model.BookChapter;
import br.com.bigois.jpa.hibernate.domain.bookstore.model.Guide;
import br.com.bigois.jpa.hibernate.domain.bookstore.model.LiteraryGenre;
import br.com.bigois.jpa.hibernate.domain.bookstore.repository.BookChapterDao;
import br.com.bigois.jpa.hibernate.domain.bookstore.repository.BookDao;
import br.com.bigois.jpa.hibernate.util.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class BookStoreDemo {
	public static void run() {
		demonstrateManagedEntity();
		demonstrateFlush();
		demonstrateDetachedEntity();
		demonstrateNamedQuery();
		demonstrateJoinFetch();
		demonstrateInheritance();
	}

	private static void demonstrateManagedEntity() {
		System.out.println("\n--- Managed entity ---");
		Book book = new Book("1984", "George Orwell", LiteraryGenre.SCIENCE_FICTION);

		try (EntityManager entityManager = JpaUtil.getEntityManager()) {
			EntityTransaction transaction = entityManager.getTransaction();
			transaction.begin();

			BookDao bookDao = new BookDao(entityManager);
			bookDao.save(book);
			System.out.println("Book is managed after persist: " + entityManager.contains(book));

			// Hibernate uses the managed Book to populate the chapter's book_id
			BookChapterDao bookChapterDao = new BookChapterDao(entityManager);
			bookChapterDao.save(new BookChapter("Chapter 1", book));

			// Dirty checking writes this change when the transaction commits
			book.setGenre(LiteraryGenre.HORROR);
			transaction.commit();
		}
	}

	private static void demonstrateFlush() {
		System.out.println("\n--- Explicit flush ---");
		Book book = new Book("Pride and Prejudice", "Jane Austen", LiteraryGenre.ROMANCE);

		try (EntityManager entityManager = JpaUtil.getEntityManager()) {
			BookDao bookDao = new BookDao(entityManager);

			// Persist before beginning the transaction so Hibernate can defer the IDENTITY insert
			bookDao.save(book);
			EntityTransaction transaction = entityManager.getTransaction();
			transaction.begin();

			System.out.println("Book ID before flush: " + book.getId());
			entityManager.flush();
			System.out.println("Book ID after flush: " + book.getId());

			// The INSERT has run and the transaction is still open until commit
			transaction.commit();
		}
	}

	private static void demonstrateDetachedEntity() {
		System.out.println("\n--- Detached entity ---");
		Book book = new Book("Frankenstein", "Mary Shelley", LiteraryGenre.HORROR);

		try (EntityManager entityManager = JpaUtil.getEntityManager()) {
			EntityTransaction transaction = entityManager.getTransaction();
			transaction.begin();

			BookDao bookDao = new BookDao(entityManager);
			bookDao.save(book);
			transaction.commit();
		}

		// Closing the EntityManager detaches the Book
		book.setGenre(LiteraryGenre.SCIENCE_FICTION);
		System.out.println("Detached book genre in memory: " + book.getGenre());

		try (EntityManager entityManager = JpaUtil.getEntityManager()) {
			BookDao bookDao = new BookDao(entityManager);
			Book storedBook = bookDao.findById(book.getId()).orElseThrow();
			System.out.println("Book genre in database: " + storedBook.getGenre());
		}
	}

	private static void demonstrateNamedQuery() {
		System.out.println("\n--- Named query ---");

		try (EntityManager entityManager = JpaUtil.getEntityManager()) {
			List<Book> books = new BookDao(entityManager).findByLiteraryGenre(LiteraryGenre.SCIENCE_FICTION);
			System.out.println("Books found: " + books.size());
		}
	}

	private static void demonstrateJoinFetch() {
		System.out.println("\n--- JOIN FETCH ---");

		try (EntityManager entityManager = JpaUtil.getEntityManager()) {
			new BookDao(entityManager)
					.findAllBook()
					.forEach(System.out::println);
		}
	}

	private static void demonstrateCriteriaQuery() {
		System.out.println("\n--- Criteria query ---");

		try (EntityManager entityManager = JpaUtil.getEntityManager()) {
			BookDao bookDao = new BookDao(entityManager);

			// WHERE 1=1 AND b1_0.id=? AND b1_0.genre=?
			List<Book> books1 = bookDao.findBookByCriteria(1L, LiteraryGenre.SCIENCE_FICTION);
			System.out.println("bookDao.findBookByCriteria(1L, LiteraryGenre.SCIENCE_FICTION) found: " + books1.size());

			// WHERE 1=1 AND b1_0.genre=?
			List<Book> books2 = bookDao.findBookByCriteria(null, LiteraryGenre.SCIENCE_FICTION);
			System.out.println("bookDao.findBookByCriteria(null, LiteraryGenre.SCIENCE_FICTION) found: " + books2.size());

			// WHERE 1=1 AND b1_0.id=?
			List<Book> books3 = bookDao.findBookByCriteria(1L, null);
			System.out.println("bookDao.findBookByCriteria(1L, null) found: " + books3.size());

			// WHERE 1=1
			List<Book> books4 = bookDao.findBookByCriteria(null, null);
			System.out.println("bookDao.findBookByCriteria(null, null) found: " + books4.size());
		}
	}

	private static void demonstrateInheritance() {
		System.out.println("\n--- Inheritance ---");

		try (EntityManager entityManager = JpaUtil.getEntityManager()) {
			Guide retrievedGuide = entityManager.find(Guide.class, 12L);
			System.out.println("Retrieved Guide: " + retrievedGuide);
		}
	}
}
