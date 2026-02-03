package dev.nadson.MagicFood.dto;

import java.util.List;

public record RecipeRequestDTO(List<Long> ingredientIds) {
}
