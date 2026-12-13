package br.com.bigois.web.crud.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Entity
@Table(name = "dishes")
public class Dish {
	@Id
	private Long id;

	@Column(nullable = false)
	private String name;

	@Column(nullable = false)
	private String description;

	@Column(nullable = false)
	private BigDecimal price;

	@Getter(AccessLevel.PRIVATE)
	@Column(nullable = false)
	private boolean available;

	@Getter(AccessLevel.PRIVATE)
	@Column(name = "preparation_time", nullable = false)
	private Integer preparationTime;

	@Getter(AccessLevel.PRIVATE)
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "menu_id", nullable = false)
	private Menu menu;

	@OneToMany(mappedBy = "dish")
	private List<Ingredient> ingredients;
}
