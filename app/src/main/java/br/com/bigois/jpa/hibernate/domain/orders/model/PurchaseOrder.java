package br.com.bigois.jpa.hibernate.domain.orders.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter(AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "purchase_orders")
public class PurchaseOrder {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NonNull
	@Column(name = "order_date", nullable = false)
	private LocalDate orderDate;

	@NotEmpty
	@OneToMany(mappedBy = "purchaseOrder", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<PurchaseOrderItem> items = new ArrayList<>();

	@NonNull
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	private Supplier supplier;

	@NonNull
	@PositiveOrZero
	@Column(name = "total", nullable = false, precision = 19, scale = 4)
	private BigDecimal total = BigDecimal.ZERO;

	public PurchaseOrder(@NonNull Supplier supplier) {
		this.supplier = supplier;
		this.orderDate = LocalDate.now();
	}

	public void addItem(OrderItem item, Integer quantity) {
		items.add(new PurchaseOrderItem(item, quantity, item.getUnitPrice(), this));
		total = total.add(item.getUnitPrice().multiply(BigDecimal.valueOf(quantity)));
	}
}
