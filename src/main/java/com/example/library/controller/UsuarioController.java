package com.example.library.controller;

import com.example.library.model.Usuario;
import com.example.library.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {
    private final UsuarioRepository repo;
    public UsuarioController(UsuarioRepository repo) { this.repo = repo; }

    @GetMapping
    public String listar(Model m) {
        m.addAttribute("usuarios", repo.findAll());
        return "usuarios/lista";
    }

    @GetMapping("/novo")
    public String novoForm(Model m) {
        m.addAttribute("usuario", new Usuario());
        return "usuarios/form";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute Usuario usuario, BindingResult br) {
        if (br.hasErrors()) return "usuarios/form";
        repo.save(usuario);
        return "redirect:/usuarios";
    }
}
