package br.com.bigois.jpa.hibernate.domain.bookstore.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@RequiredArgsConstructor
@Entity
@Table(name = "books")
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
}
