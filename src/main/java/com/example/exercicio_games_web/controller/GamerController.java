package com.example.exercicio_games_web.controller;


import com.example.exercicio_games_web.model.GamerModel;
import com.example.exercicio_games_web.service.GamerService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class GamerController
{
    private final GamerService service;

    @GetMapping("/")
    public String listar(Model model)
    {
        model.addAttribute("gamers", service.listar());

        return "lista";
    }

    @GetMapping("/novo")
    public String novo(Model model)
    {
        model.addAttribute("gamer", new GamerModel());

        return "form";
    }

    @PostMapping("/salvar")
    public  String salvar(GamerModel gamer)
    {
        service.salvar(gamer);

        return "redirect:/";
    }


    @GetMapping("/editar/{id}")
    public String deletar(@PathVariable Long id, Model model)
    {
        GamerModel gamer = service.findById(id);

        model.addAttribute("gamer", gamer);

        return "form";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id)
    {
        service.deletar(id);

        return "redirect:/";
    }



}
