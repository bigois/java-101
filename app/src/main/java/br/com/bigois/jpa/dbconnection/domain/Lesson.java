package br.com.bigois.jpa.dbconnection.domain;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@RequiredArgsConstructor
public class Lesson {
	private Long id;

	@NonNull
	private final String title;

	private final int position;

	@NonNull
	private final Long courseId;
}
