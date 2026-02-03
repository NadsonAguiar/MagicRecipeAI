package dev.nadson.MagicFood.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FoodResponseDTO {

    private Long id;
    private String nome;
    private Integer quantidade;
    private LocalDate validade;

}
