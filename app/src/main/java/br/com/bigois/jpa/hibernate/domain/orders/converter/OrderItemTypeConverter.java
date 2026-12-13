package br.com.bigois.jpa.hibernate.domain.orders.converter;

import br.com.bigois.jpa.hibernate.domain.orders.model.OrderItemType;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class OrderItemTypeConverter implements AttributeConverter<OrderItemType, String> {
	@Override
	public String convertToDatabaseColumn(OrderItemType type) {
		return type == null ? null : type.getCode();
	}

	@Override
	public OrderItemType convertToEntityAttribute(String code) {
		return code == null ? null : OrderItemType.fromCode(code);
	}
}
