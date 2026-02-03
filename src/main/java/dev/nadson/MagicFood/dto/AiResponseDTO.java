package dev.nadson.MagicFood.dto;

import java.util.List;

public record AiResponseDTO(
        List<ChoiceDTO> choices
) {}
