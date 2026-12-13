package br.com.bigois.jpa.simpleInsert.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;

@Getter(AccessLevel.PRIVATE)
@Entity
@Table(name = "pets")
public class Pet {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

	@Column(nullable = false)
	private String name;

	@Column(nullable = false)
	private int age;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private AnimalType type;

	@Transient
	private boolean hasHealthPlan;

	protected Pet() {
	}

	public Pet(String name, int age, AnimalType type) {
		this.name = name;
		this.age = age;
		this.type = type;
	}

	private Pet(Long id, String name, int age, AnimalType type) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.type = type;
	}
}
