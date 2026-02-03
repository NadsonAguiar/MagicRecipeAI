package dev.nadson.MagicFood.repository;

import dev.nadson.MagicFood.model.FoodModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoodRepository extends JpaRepository<FoodModel, Long> {}
