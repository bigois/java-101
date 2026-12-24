package br.com.bigois.jpa.orderintegrity;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import java.util.UUID;

@Entity
@Table(
		name = "orders",
		uniqueConstraints = @UniqueConstraint(name = Order.REFERENCE_CONSTRAINT, columnNames = "order_ref"),
		check = @CheckConstraint(name = "ck_orders_positive_quantity", constraint = "quantity > 0")
)
class Order {
	static final String REFERENCE_CONSTRAINT = "uk_orders_order_ref";

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "order_ref", nullable = false)
	private UUID reference;

	@Column(nullable = false)
	private int quantity;

	protected Order() {
	}

	Order(UUID reference, int quantity) {
		this.reference = reference;
		this.quantity = quantity;
	}
}
