package br.com.bigois.jpa.hibernate.domain.orders.repository;

import br.com.bigois.jpa.hibernate.domain.orders.model.OrderItem;
import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class OrderItemDao {
	private final EntityManager entityManager;

	public void save(OrderItem entity) {
		entityManager.persist(entity);
	}
}
