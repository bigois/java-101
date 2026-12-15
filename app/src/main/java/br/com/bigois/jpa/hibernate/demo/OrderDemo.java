package br.com.bigois.jpa.hibernate.demo;

import br.com.bigois.jpa.hibernate.domain.orders.model.OrderItem;
import br.com.bigois.jpa.hibernate.domain.orders.model.OrderItemType;
import br.com.bigois.jpa.hibernate.domain.orders.model.PurchaseOrder;
import br.com.bigois.jpa.hibernate.domain.orders.model.Supplier;
import br.com.bigois.jpa.hibernate.domain.orders.repository.OrderItemDao;
import br.com.bigois.jpa.hibernate.domain.orders.repository.PurchaseOrderDao;
import br.com.bigois.jpa.hibernate.domain.orders.repository.SupplierDao;
import br.com.bigois.jpa.hibernate.domain.orders.vo.PurchaseReportVO;
import br.com.bigois.jpa.hibernate.domain.orders.vo.SupplierPurchaseReportVO;
import br.com.bigois.jpa.hibernate.util.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class OrderDemo {
	public static void run() {
		demonstrateManagedEntity();
		demonstrateAggregateFunction();
		demonstratePurchaseReport();
	}

	private static void demonstrateManagedEntity() {
		System.out.println("\n--- Managed entity ---");

		try (EntityManager entityManager = JpaUtil.getEntityManager()) {
			EntityTransaction transaction = entityManager.getTransaction();
			transaction.begin();

			Supplier supplier = new Supplier("Organa Code", "47467850000168");
			new SupplierDao(entityManager).save(supplier);

			OrderItem item1 = new OrderItem("Coffee", OrderItemType.CONSUMABLE, new BigDecimal("2.20"));
			OrderItem item2 = new OrderItem("Tea", OrderItemType.CONSUMABLE, new BigDecimal("1.50"));
			new OrderItemDao(entityManager).save(item1);
			new OrderItemDao(entityManager).save(item2);

			PurchaseOrder order = new PurchaseOrder(supplier);
			order.addItem(item1, 2);
			order.addItem(item2, 1);
			new PurchaseOrderDao(entityManager).save(order);

			transaction.commit();
		}
	}

	private static void demonstrateAggregateFunction() {
		System.out.println("\n--- Aggregate functions ---");

		try (EntityManager entityManager = JpaUtil.getEntityManager()) {
			BigDecimal total = new PurchaseOrderDao(entityManager).sumTotalPurchases();
			System.out.println("Total purchases: " + total);
		}
	}

	private static void demonstratePurchaseReport() {
		System.out.println("\n--- Purchases by product and supplier ---");

        try (EntityManager entityManager = JpaUtil.getEntityManager()) {
            // SELECT product.name, SUM(line.quantity), MAX(purchase.orderDate)
			List<PurchaseReportVO> purchasesByProduct = new PurchaseOrderDao(entityManager).getPurchaseReport();
			purchasesByProduct.forEach(System.out::println);

			// SELECT NEW br.com.bigois.jpa.hibernate.domain.orders.vo.SupplierPurchaseReportVO(supplier.name, SUM(purchase.total))
			List<SupplierPurchaseReportVO> purchasesBySupplier = new PurchaseOrderDao(entityManager).getSupplierPurchaseReport();
			purchasesBySupplier.forEach(System.out::println);
        }
	}
}
