package com.example.exercicio_games_web.service;

import com.example.exercicio_games_web.model.GamerModel;
import com.example.exercicio_games_web.repository.GamerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class GamerService
{
    private final GamerRepository repository;

    public List<GamerModel> listar()
    {
        return repository.findAll();
    }

    public GamerModel findById(Long id)
    {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Usuário não encontrado!"));
    }

    public GamerModel salvar(GamerModel gamer)
    {
        return repository.save(gamer);
    }

    public GamerModel atualizar(Long id, GamerModel gamer)
    {
        GamerModel gamerNovo = findById(id);

        gamerNovo.setNickname(gamer.getNickname());
        gamerNovo.setEmail(gamer.getEmail());
        gamerNovo.setJogoFavorito(gamer.getJogoFavorito());
        gamerNovo.setNivel(gamer.getNivel());

        return salvar(gamerNovo);
    }

    public void deletar(Long id)
    {
        repository.deleteById(id);
    }
}
