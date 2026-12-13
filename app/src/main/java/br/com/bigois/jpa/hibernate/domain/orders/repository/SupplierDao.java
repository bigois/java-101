package br.com.bigois.jpa.hibernate.domain.orders.repository;

import br.com.bigois.jpa.hibernate.domain.orders.model.Supplier;
import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
public class SupplierDao {
	private final EntityManager entityManager;

	public List<Supplier> findAll() {
		return entityManager
				.createQuery("SELECT e FROM Supplier e", Supplier.class)
				.getResultList();
	}

	public Optional<Supplier> findById(Long id) {
		return Optional.ofNullable(entityManager.find(Supplier.class, id));
	}

	public void save(Supplier entity) {
		entityManager.persist(entity);
	}

	public Supplier update(Supplier entity) {
		return entityManager.merge(entity);
	}

	public void delete(Supplier entity) {
		if (entity.getId() != null) {
			findById(entity.getId()).ifPresent(entityManager::remove);
		}
	}
}
