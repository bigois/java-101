package br.com.bigois.jpa.hibernate.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class JpaUtil {
	private static final EntityManagerFactory ENTITY_MANAGER_FACTORY =
			jakarta.persistence.Persistence.createEntityManagerFactory("h2-persistence-unit");

	public static EntityManager getEntityManager() {
		return ENTITY_MANAGER_FACTORY.createEntityManager();
	}
}
