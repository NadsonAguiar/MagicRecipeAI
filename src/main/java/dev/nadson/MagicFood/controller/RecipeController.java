package dev.nadson.MagicFood.controller;

import dev.nadson.MagicFood.dto.RecipeRequestDTO;
import dev.nadson.MagicFood.model.FoodModel;
import dev.nadson.MagicFood.service.GptService;
import dev.nadson.MagicFood.service.RecipeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/recipe")
public class RecipeController {

    private final GptService gptService;
    private final RecipeService recipeService;
    public RecipeController(GptService gptService, RecipeService recipeService) {
        this.gptService = gptService;
        this.recipeService = recipeService;
    }

    @PostMapping("/generate")
    public ResponseEntity<String> gerarReceitaComIa(
            @RequestBody RecipeRequestDTO request){
        String receita = recipeService.gerarReceitaComIngredientes(request);
        return ResponseEntity.ok(receita);

    }
}
