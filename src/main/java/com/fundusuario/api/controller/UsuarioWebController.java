package com.fundusuario.api.controller;

import com.fundusuario.api.repository.UsuarioRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UsuarioWebController {

    private final UsuarioRepository repo;

    public UsuarioWebController(UsuarioRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/usuarios")
    public String viewUsuarios(Model model) {
        model.addAttribute("usuarios", repo.findAll());
        return "usuarios";
    }
}
