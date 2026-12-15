package br.com.bigois.jpa.hibernate.domain.orders.repository;

import br.com.bigois.jpa.hibernate.domain.orders.model.PurchaseOrder;
import br.com.bigois.jpa.hibernate.domain.orders.vo.PurchaseReportVO;
import br.com.bigois.jpa.hibernate.domain.orders.vo.SupplierPurchaseReportVO;
import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
public class PurchaseOrderDao {
	private final EntityManager entityManager;

	public void save(PurchaseOrder entity) {
		entityManager.persist(entity);
	}

	public BigDecimal sumTotalPurchases() {
		return entityManager
				.createQuery("SELECT SUM(e.total) FROM PurchaseOrder e", BigDecimal.class)
				.getSingleResult();
	}

	public List<PurchaseReportVO> getPurchaseReport() {
		// Implicit constructor projection provided by Hibernate
		return entityManager.createQuery("""
					SELECT product.name, SUM(line.quantity), MAX(purchase.info.orderDate)
					FROM PurchaseOrder purchase
					JOIN purchase.items line
					JOIN line.orderItem product
					GROUP BY product.id
					ORDER BY 2 DESC
				""", PurchaseReportVO.class).getResultList();
	}

	public List<SupplierPurchaseReportVO> getSupplierPurchaseReport() {
		// Explicit constructor projection using standard JPA syntax
		return entityManager.createQuery("""
					SELECT NEW br.com.bigois.jpa.hibernate.domain.orders.vo.SupplierPurchaseReportVO(
						supplier.name, SUM(purchase.total)
					)
					FROM PurchaseOrder purchase
					JOIN purchase.info.supplier supplier
					GROUP BY supplier.id, supplier.name
					ORDER BY supplier.name
				""", SupplierPurchaseReportVO.class).getResultList();
	}
}
