package dev.nadson.MagicFood.client;

import dev.nadson.MagicFood.config.AiClientConfig;
import dev.nadson.MagicFood.dto.AiResponseDTO;
import dev.nadson.MagicFood.service.GptService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
public class AiClient {

    private final RestClient restClient;


    @Value("${api.url}")
    private String iaApiUrl;

    @Value("${api.key}")
    private String apiKey;


    public AiClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public String requestIA(String prompt){
        AiResponseDTO responseDTO = restClient.post()
                .uri(iaApiUrl)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey)
                .contentType(MediaType.APPLICATION_JSON)
                .body(
                    Map.of(
                        "model", "llama-3.3-70b-versatile",
                        "messages", List.of(
                                Map.of("role", "user","content", prompt)
                        )
                    )
                )
                .retrieve()
                .onStatus(
                        status -> status.value() == 401,
                        ((request, response) -> {
                             throw new RuntimeException("❌ API Key inválida ou não autorizada (401)");
                        })
                )
                .onStatus(
                        status -> status.value() == 429,
                        ((request, response) -> {
                            throw new RuntimeException("⚠️ Limite de requisições atingido (429). Tente novamente mais tarde.");
                        })
                )
                .body(AiResponseDTO.class);
        if( responseDTO == null  ||
            responseDTO.choices() == null ||
            responseDTO.choices().isEmpty() ||
            responseDTO.choices().get(0).message() == null ||
            responseDTO.choices().get(0).message().content() == null
        ){
            throw new RuntimeException("Resposta inválida da IA");
        }

        return responseDTO
                .choices()
                .get(0)
                .message()
                .content();
    }

}
