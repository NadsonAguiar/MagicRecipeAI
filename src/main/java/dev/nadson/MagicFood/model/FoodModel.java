package dev.nadson.MagicFood.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "food_item")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FoodModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "quantidade")
    private Integer quantidade;

    @Column(name = "validade")
    private LocalDate validade;

    @PrePersist
    void onCreate(){
        if(validade == null){
            this.validade = LocalDate.now().plusMonths(2);
        }
    }
}
