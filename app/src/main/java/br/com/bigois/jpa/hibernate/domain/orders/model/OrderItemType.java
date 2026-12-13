package br.com.bigois.jpa.hibernate.domain.orders.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum OrderItemType {
	RAW_MATERIAL("RW"),
	FINISHED_PRODUCT("FP"),
	CONSUMABLE("CN"),
	SERVICE("SV"),
	OTHER("OT");

	private final String code;

	public static OrderItemType fromCode(String code) {
		for (OrderItemType type : values()) {
			if (type.getCode().equals(code)) {
				return type;
			}
		}

		throw new IllegalArgumentException("Unknown OrderItemType code: " + code);
	}
}
