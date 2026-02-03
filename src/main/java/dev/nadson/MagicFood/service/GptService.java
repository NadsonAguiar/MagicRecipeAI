package dev.nadson.MagicFood.service;

import dev.nadson.MagicFood.client.AiClient;
import dev.nadson.MagicFood.model.FoodModel;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GptService {

    private final AiClient aiClient;

    public GptService(AiClient aiClient) {
        this.aiClient = aiClient;
    }

    public String gerarPromptReceita(String ingrediente){
        String prompt = """
                Crie uma receita detalhada e criativa usando os seguintes ingredientes: %s.
                Inclua título, ingredientes com quantidades, modo de preparo passo a passo, e tempo de preparo.
                """.formatted(ingrediente);
        return prompt;
    }



}
