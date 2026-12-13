package br.com.bigois.jpa.viewrelation.entity;

import br.com.bigois.jpa.viewrelation.converter.TrimTrailingConverter;
import br.com.bigois.jpa.viewrelation.id.UnitOfMeasureId;
import jakarta.persistence.*;
import lombok.*;

@Getter(AccessLevel.PRIVATE)
@Setter(AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@ToString
@Entity
@Table(name = "SAH990")
@IdClass(UnitOfMeasureId.class)
class UnitOfMeasure {
	@Id
	@Column(name = "AH_FILIAL")
	private String branch;

	@Id
	@Column(name = "AH_UNIMED")
	private String code;

	@Column(name = "AH_DESCPO")
	@Convert(converter = TrimTrailingConverter.class)
	private String description;
}
