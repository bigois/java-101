package br.com.bigois.jpa.hibernate.domain.bookstore.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@RequiredArgsConstructor
@Entity
@Table(name = "books")
@NamedQuery(name = "Book.findByLiteraryGenre", query = "SELECT b FROM Book b WHERE b.genre = :genre")
@Inheritance(strategy = InheritanceType.JOINED)
public class Book {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Getter(AccessLevel.PRIVATE)
	@NonNull
	@Column(nullable = false)
	private String title;

	@Getter(AccessLevel.PRIVATE)
	@NonNull
	@Column(nullable = false)
	private String author;

	@Setter
	@NonNull
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private LiteraryGenre genre;

	@OneToMany(mappedBy = "book", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<BookChapter> chapters = new ArrayList<>();
}
