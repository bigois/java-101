package br.com.bigois.jpa.query.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter(AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Entity
@Table(name = "galaxies")
class Galaxy {
	@Id
	private Long id;

	@Getter(AccessLevel.PACKAGE)
	@Column(name = "name")
	private String name;

	@Column(name = "size")
	private Long size;

	@OneToMany(mappedBy = "galaxy")
	private List<Planet> planets;
}
