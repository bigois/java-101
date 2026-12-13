package br.com.bigois.jpa.hibernate.domain.orders.vo;

import lombok.*;

import java.time.LocalDate;

// Value Object (VO) is a design pattern used to represent a simple
// object that contains data but has no identity or behavior
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseReportVO {
	private String productName;
	private Long totalQuantity;
	private LocalDate lastPurchaseDate;
}
