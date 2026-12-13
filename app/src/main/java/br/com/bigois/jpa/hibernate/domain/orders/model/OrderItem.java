package br.com.bigois.jpa.hibernate.domain.orders.model;

import br.com.bigois.jpa.hibernate.domain.orders.converter.OrderItemTypeConverter;
import jakarta.persistence.*;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@Getter(AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@RequiredArgsConstructor
@Entity
@Table(name = "items")
public class OrderItem {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NonNull
	@Size(min = 3, max = 100)
	@Column(nullable = false)
	private String name;

	@NonNull
	@Column(nullable = false, length = 2)
	@Convert(converter = OrderItemTypeConverter.class)
	private OrderItemType type;

	@Getter(AccessLevel.PACKAGE)
	@NonNull
	@PositiveOrZero
	@Column(name = "unit_price", nullable = false, precision = 19, scale = 4)
	private BigDecimal unitPrice;
}
