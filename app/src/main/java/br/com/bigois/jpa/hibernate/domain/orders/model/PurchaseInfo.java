package br.com.bigois.jpa.hibernate.domain.orders.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.*;

import java.time.LocalDate;

@ToString
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class PurchaseInfo {
	@NonNull
	@Column(name = "order_date", nullable = false)
	private LocalDate orderDate;

	@NonNull
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	private Supplier supplier;
}
