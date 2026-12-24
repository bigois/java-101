package br.com.bigois.jpa.orderintegrity;

import org.hibernate.SessionFactory;
import org.hibernate.exception.ConstraintViolationException;
import org.hibernate.exception.ConstraintViolationException.ConstraintKind;

import java.util.UUID;

class OrderService {
	private final SessionFactory sessionFactory;

	OrderService(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}

	void createOrder(UUID reference, int quantity) {
		try {
			sessionFactory.inTransaction(session -> session.persist(new Order(reference, quantity)));
		} catch (ConstraintViolationException exception) {
			if (exception.getKind() == ConstraintKind.UNIQUE
					&& Order.REFERENCE_CONSTRAINT.equalsIgnoreCase(getConstraintIdentifier(exception))) {
				throw new OrderIntegrityViolationException(exception);
			}
			throw exception;
		}
	}

	private static String getConstraintIdentifier(ConstraintViolationException exception) {
		String constraintName = exception.getConstraintName();
		if (constraintName == null) {
			return null;
		}
		// H2 reports the schema-qualified constraint followed by the backing index
		String qualifiedName = constraintName.split(" ", 2)[0];
		return qualifiedName.substring(qualifiedName.lastIndexOf('.') + 1);
	}
}
