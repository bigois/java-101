package br.com.bigois.jpa.orderintegrity;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.UUID;

class OrderIntegrityApp {
	private OrderIntegrityApp() {
	}

	public static void main(String[] args) {
		try (SessionFactory sessionFactory = openDatabase()) {
			OrderService service = new OrderService(sessionFactory);
			UUID reference = UUID.randomUUID();
			service.createOrder(reference, 1);
			try {
				service.createOrder(reference, 2);
			} catch (OrderIntegrityViolationException exception) {
				System.out.println(exception.getMessage());
			}
		}
	}

	static SessionFactory openDatabase() {
		return new Configuration()
				.addAnnotatedClass(Order.class)
				.setProperty("jakarta.persistence.jdbc.url", "jdbc:h2:mem:" + UUID.randomUUID())
				.setProperty("jakarta.persistence.jdbc.user", "sa")
				.setProperty("hibernate.hbm2ddl.auto", "create-drop")
				.buildSessionFactory();
	}
}
