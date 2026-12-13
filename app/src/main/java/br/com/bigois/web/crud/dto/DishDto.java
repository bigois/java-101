package br.com.bigois.web.crud.dto;

import br.com.bigois.web.crud.model.Dish;

import java.math.BigDecimal;

record DishDto(
		Long id,
		String name,
		String description,
		BigDecimal price
) {
	DishDto(Dish dish) {
		this(
				dish.getId(),
				dish.getName(),
				dish.getDescription(),
				dish.getPrice()
		);
	}
}
