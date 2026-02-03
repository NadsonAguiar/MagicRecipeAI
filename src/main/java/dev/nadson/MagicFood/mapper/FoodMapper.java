package dev.nadson.MagicFood.mapper;

import dev.nadson.MagicFood.dto.FoodRequestDTO;
import dev.nadson.MagicFood.dto.FoodResponseDTO;
import dev.nadson.MagicFood.model.FoodModel;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FoodMapper {

    public FoodModel toModel(FoodRequestDTO request){
        FoodModel model = new FoodModel();
        model.setNome(request.getNome());
        model.setQuantidade(request.getQuantidade());
        model.setValidade(request.getValidade());
        return model;
    }

    public FoodResponseDTO toResponseDto(FoodModel model){
        FoodResponseDTO dto = new FoodResponseDTO();
        dto.setId(model.getId());
        dto.setNome(model.getNome());
        dto.setQuantidade(model.getQuantidade());
        dto.setValidade(model.getValidade());
        return dto;

    }

    public void updateModel(FoodRequestDTO dto, FoodModel model){
        model.setNome(dto.getNome());
        model.setQuantidade(dto.getQuantidade());
        model.setValidade(dto.getValidade());
    }

    public List<FoodResponseDTO> toResponseDtoList(List<FoodModel> models){
        return models
            .stream()
            .map(this::toResponseDto)
            .toList();
    }
}
