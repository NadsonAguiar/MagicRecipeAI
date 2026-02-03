package dev.nadson.MagicFood.controller;

import dev.nadson.MagicFood.dto.FoodRequestDTO;
import dev.nadson.MagicFood.dto.FoodResponseDTO;
import dev.nadson.MagicFood.service.FoodService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/food")
public class FoodController {

    private final FoodService service;
    public FoodController(FoodService service) {
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<FoodResponseDTO> criar(
        @RequestBody FoodRequestDTO request){
        FoodResponseDTO response = service.criar(request);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FoodResponseDTO> buscarPorId(
        @PathVariable Long id){
        FoodResponseDTO response = service.buscarPorId(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<FoodResponseDTO>> listar(){
        List<FoodResponseDTO> responses = service.listarTodos();
        return ResponseEntity.ok(responses);
    }

    @PutMapping("/{id}/atualizar")
    public ResponseEntity<FoodResponseDTO> atualizar(
        @PathVariable Long id,
        @RequestBody FoodRequestDTO dto){
        FoodResponseDTO response = service.atualizar(id, dto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
        @PathVariable Long id){
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

}
