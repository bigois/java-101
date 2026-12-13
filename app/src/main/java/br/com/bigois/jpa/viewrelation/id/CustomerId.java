package br.com.bigois.jpa.viewrelation.id;

import lombok.*;

@Getter(AccessLevel.PRIVATE)
@Setter(AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@EqualsAndHashCode
public class CustomerId {
	private String branch;
	private String code;
	private String store;
}
