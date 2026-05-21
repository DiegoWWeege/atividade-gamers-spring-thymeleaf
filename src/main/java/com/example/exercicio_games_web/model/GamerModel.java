package com.example.exercicio_games_web.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "gamer")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class GamerModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nickname;
    private String email;
    private String jogoFavorito;
    private int nivel;

}
