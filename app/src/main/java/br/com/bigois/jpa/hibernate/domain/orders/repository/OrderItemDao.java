package br.com.bigois.jpa.hibernate.domain.orders.repository;

import br.com.bigois.jpa.hibernate.domain.orders.model.OrderItem;
import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
public class OrderItemDao {
	private final EntityManager entityManager;

	public List<OrderItem> findAll() {
		return entityManager
				.createQuery("SELECT e FROM OrderItem e", OrderItem.class)
				.getResultList();
	}

	public Optional<OrderItem> findById(Long id) {
		return Optional.ofNullable(entityManager.find(OrderItem.class, id));
	}

	public void save(OrderItem entity) {
		entityManager.persist(entity);
	}

	public OrderItem update(OrderItem entity) {
		return entityManager.merge(entity);
	}

	public void delete(OrderItem entity) {
		if (entity.getId() != null) {
			findById(entity.getId()).ifPresent(entityManager::remove);
		}
	}
}
