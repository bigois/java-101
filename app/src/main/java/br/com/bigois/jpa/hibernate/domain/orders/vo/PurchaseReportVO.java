package br.com.bigois.jpa.hibernate.domain.orders.vo;

import lombok.*;

import java.time.LocalDate;

// Value Object (VO) is a design pattern used to represent a simple
// object that contains data but has no identity or behavior
@Getter(AccessLevel.PRIVATE)
@Setter(AccessLevel.PRIVATE)
@ToString
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class PurchaseReportVO {
	private String productName;
	private Long totalQuantity;
	private LocalDate lastPurchaseDate;
}
