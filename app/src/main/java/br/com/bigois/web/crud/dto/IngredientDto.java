package br.com.bigois.web.crud.dto;

import br.com.bigois.web.crud.model.Ingredient;

record IngredientDto(
		String name
) {
	IngredientDto(Ingredient ingredient) {
		this(
				ingredient.getName()
		);
	}
}
