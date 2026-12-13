package br.com.bigois.jpa.hibernate.domain.orders.vo;

import java.math.BigDecimal;

// A record simplifies constructor projections by providing the required constructor automatically
public record SupplierPurchaseReportVO(String supplierName, BigDecimal totalPurchases) {
}
