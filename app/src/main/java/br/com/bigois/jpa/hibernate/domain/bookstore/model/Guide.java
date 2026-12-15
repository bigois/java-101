package br.com.bigois.jpa.hibernate.domain.bookstore.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "guides")
@PrimaryKeyJoinColumn(name = "book_id")
public class Guide extends Book {
	@Column(name = "is_illustrated", nullable = false)
	private boolean isIllustrated;
}
