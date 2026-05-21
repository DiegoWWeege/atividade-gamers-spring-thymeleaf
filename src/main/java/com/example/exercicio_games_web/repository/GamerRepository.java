package com.example.exercicio_games_web.repository;

import com.example.exercicio_games_web.model.GamerModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GamerRepository extends JpaRepository<GamerModel, Long> {
}
