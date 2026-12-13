package br.com.bigois.jpa.hibernate.domain.orders.repository;

import br.com.bigois.jpa.hibernate.domain.orders.model.Supplier;
import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class SupplierDao {
	private final EntityManager entityManager;

	public void save(Supplier entity) {
		entityManager.persist(entity);
	}
}
