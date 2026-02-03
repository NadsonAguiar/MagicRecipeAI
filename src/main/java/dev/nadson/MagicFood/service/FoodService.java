package dev.nadson.MagicFood.service;

import dev.nadson.MagicFood.dto.FoodRequestDTO;
import dev.nadson.MagicFood.dto.FoodResponseDTO;
import dev.nadson.MagicFood.mapper.FoodMapper;
import dev.nadson.MagicFood.model.FoodModel;
import dev.nadson.MagicFood.repository.FoodRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodService {

    private final FoodRepository repository;
    private final FoodMapper mapper;
    public FoodService(FoodRepository repository, FoodMapper mapper) {
        this.repository = repository;
        this.mapper     = mapper;
    }


    public FoodResponseDTO criar(FoodRequestDTO request){
        FoodModel model = mapper.toModel(request);
        FoodModel salvo = repository.save(model);
        return mapper.toResponseDto(salvo);
    }

    public List<FoodResponseDTO> listarTodos(){
        List<FoodModel> listar = repository.findAll();
        return mapper.toResponseDtoList(listar);
    }

    public FoodResponseDTO buscarPorId(Long id){
        FoodModel model = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Alimento não encontrado"));
        return mapper.toResponseDto(model);
    }

    public FoodResponseDTO atualizar(Long id, FoodRequestDTO dto){
        FoodModel model = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("ID não encontrado para atualizar"));
        mapper.updateModel(dto, model);
        FoodModel update = repository.save(model);
        return mapper.toResponseDto(update);
    }

    public void deletar(Long id){
        FoodModel model = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("ID não encontrado"));
        repository.delete(model);
    }


    public List<FoodModel> listarPorId(List<Long> ids){
        return repository.findAllById(ids);
    }

}
