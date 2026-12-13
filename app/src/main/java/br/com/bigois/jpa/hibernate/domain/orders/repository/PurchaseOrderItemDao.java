package br.com.bigois.jpa.hibernate.domain.orders.repository;

import br.com.bigois.jpa.hibernate.domain.orders.model.PurchaseOrderItem;
import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
public class PurchaseOrderItemDao {
	private final EntityManager entityManager;

	public List<PurchaseOrderItem> findAll() {
		return entityManager
				.createQuery("SELECT e FROM PurchaseOrderItem e", PurchaseOrderItem.class)
				.getResultList();
	}

	public Optional<PurchaseOrderItem> findById(Long id) {
		return Optional.ofNullable(entityManager.find(PurchaseOrderItem.class, id));
	}
}
