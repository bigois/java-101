package br.com.bigois.jpa.orderintegrity;

import org.hibernate.SessionFactory;
import org.hibernate.exception.ConstraintViolationException;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderServiceTest {
	@Test
	void shouldTranslateDuplicateOrderReferenceAndKeepTheOriginalOrder() {
		try (SessionFactory sessionFactory = OrderIntegrityApp.openDatabase()) {
			OrderService service = new OrderService(sessionFactory);
			UUID reference = UUID.randomUUID();
			service.createOrder(reference, 1);

			assertThrows(OrderIntegrityViolationException.class, () -> service.createOrder(reference, 2));

			long orderCount = sessionFactory.fromTransaction(session ->
					session.createSelectionQuery("select count(*) from Order", Long.class).getSingleResult());
			assertEquals(1L, orderCount);
		}
	}

	@Test
	void shouldPropagateAnUnrelatedCheckConstraintFailure() {
		try (SessionFactory sessionFactory = OrderIntegrityApp.openDatabase()) {
			OrderService service = new OrderService(sessionFactory);

			assertThrows(ConstraintViolationException.class, () -> service.createOrder(UUID.randomUUID(), 0));
		}
	}
}
