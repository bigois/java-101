package br.com.bigois.jpa.hibernate.domain.orders.repository;

import br.com.bigois.jpa.hibernate.domain.orders.model.PurchaseOrder;
import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
public class PurchaseOrderDao {
	private final EntityManager entityManager;

	public void save(PurchaseOrder entity) {
		entityManager.persist(entity);
	}

	public BigDecimal sumTotalPurchases() {
		return entityManager
				.createQuery("SELECT SUM(e.total) FROM PurchaseOrder e", BigDecimal.class)
				.getSingleResult();
	}
}
