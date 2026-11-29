package br.com.bigois.jpa.dbconnection.domain;

import lombok.*;

@Getter
// @Setter only creates setters for non-final fields
@Setter
@ToString
@AllArgsConstructor
@RequiredArgsConstructor
public class Course {
	private Long id;

	@NonNull
	private final String title;
}
