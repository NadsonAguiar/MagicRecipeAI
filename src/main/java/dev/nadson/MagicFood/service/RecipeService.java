package dev.nadson.MagicFood.service;

import dev.nadson.MagicFood.client.AiClient;
import dev.nadson.MagicFood.dto.RecipeRequestDTO;
import dev.nadson.MagicFood.model.FoodModel;
import dev.nadson.MagicFood.repository.FoodRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecipeService {

    private final FoodService foodService;
    private final AiClient aiClient;
    private final GptService gptService;

    public RecipeService(FoodService foodService, AiClient aiClient, GptService gptService) {
        this.foodService = foodService;
        this.aiClient = aiClient;
        this.gptService = gptService;
    }


    public String gerarReceitaComIngredientes(RecipeRequestDTO request){

        // 🔹 LOG 1 — logo no começo
        System.out.println("Ingredientes recebidos (IDs): " +
                (request != null ? request.ingredientIds() : "request null"));

        if( request == null ||
            request.ingredientIds() == null ||
            request.ingredientIds().isEmpty()){
            throw  new IllegalArgumentException("Lista de ingredientes não pode ser nula ou vazia");
        }

        List<FoodModel> alimentos = foodService.listarPorId(request.ingredientIds());
        if(alimentos.isEmpty() || alimentos.size() != request.ingredientIds().size()){
            throw  new IllegalArgumentException("Um ou mais ingredientes não foram encontrados");
        }

        // 🔹 LOG 2 — após buscar no banco
        System.out.println("Alimentos encontrados no banco: " +
                alimentos.stream().map(FoodModel::getNome).toList());

        String ingredientes = alimentos.stream()
                .map(FoodModel::getNome)
                .collect(Collectors.joining(", "));

        // 🔹 LOG 3 — antes de chamar a IA
        System.out.println("Prompt enviado para IA: " + ingredientes);

        String prompt = gptService.gerarPromptReceita(ingredientes);

        return aiClient.requestIA(prompt);
    }



}
