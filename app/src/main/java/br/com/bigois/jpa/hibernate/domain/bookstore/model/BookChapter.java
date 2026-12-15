package br.com.bigois.jpa.hibernate.domain.bookstore.model;

import jakarta.persistence.*;
import lombok.*;

@Getter(AccessLevel.PRIVATE)
@ToString(exclude = "book")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@RequiredArgsConstructor
@Entity
@Table(name = "book_chapters")
public class BookChapter {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NonNull
	@Column(nullable = false)
	private String title;

	// optional = false means the foreign key cannot be null, so the chapter must always belong to a book
	@NonNull
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "book_id", nullable = false)
	private Book book;
}
