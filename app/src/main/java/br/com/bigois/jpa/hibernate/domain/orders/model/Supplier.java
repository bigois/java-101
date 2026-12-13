package br.com.bigois.jpa.hibernate.domain.orders.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
@RequiredArgsConstructor
@Getter(AccessLevel.PRIVATE)
@Entity
@Table(name = "suppliers")
public class Supplier {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NonNull
	@Column(nullable = false)
	@Size(min = 3, max = 100)
	private String name;

	@NonNull
	@Column(nullable = false)
	@Size(min = 11, max = 14)
	private String document;
}
