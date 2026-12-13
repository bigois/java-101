package br.com.bigois.jpa.linkedinsert.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;

@Getter
@Entity
@Table(name = "candidates")
public class Candidate {
	@Getter(AccessLevel.PRIVATE)
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

	@Column(nullable = false)
	private String name;

	@Getter(AccessLevel.PRIVATE)
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "party_id")
	private PoliticalParty party;

	protected Candidate() {
	}

	public Candidate(String name, PoliticalParty party) {
		this.name = name;
		this.party = party;
	}

	public Candidate(Long id, String name, PoliticalParty party) {
		this.id = id;
		this.name = name;
		this.party = party;
	}
}
