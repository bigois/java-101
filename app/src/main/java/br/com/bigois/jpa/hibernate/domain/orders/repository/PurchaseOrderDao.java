package br.com.bigois.jpa.hibernate.domain.orders.repository;

import br.com.bigois.jpa.hibernate.domain.orders.model.PurchaseOrder;
import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
public class PurchaseOrderDao {
	private final EntityManager entityManager;

	public List<PurchaseOrder> findAll() {
		return entityManager
				.createQuery("SELECT e FROM PurchaseOrder e", PurchaseOrder.class)
				.getResultList();
	}

	public Optional<PurchaseOrder> findById(Long id) {
		return Optional.ofNullable(entityManager.find(PurchaseOrder.class, id));
	}

	public void save(PurchaseOrder entity) {
		entityManager.persist(entity);
	}

	public PurchaseOrder update(PurchaseOrder entity) {
		return entityManager.merge(entity);
	}

	public void delete(PurchaseOrder entity) {
		if (entity.getId() != null) {
			findById(entity.getId()).ifPresent(entityManager::remove);
		}
	}

	public BigDecimal sumTotalPurchases() {
		return entityManager
				.createQuery("SELECT SUM(e.total) FROM PurchaseOrder e", BigDecimal.class)
				.getSingleResult();
	}
}
