package com.example.library.controller;

import com.example.library.repository.LivroRepository;
import com.example.library.repository.UsuarioRepository;
import com.example.library.repository.EmprestimoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final LivroRepository livroRepository;
    private final UsuarioRepository usuarioRepository;
    private final EmprestimoRepository emprestimoRepository;

    public HomeController(LivroRepository livroRepository,
                          UsuarioRepository usuarioRepository,
                          EmprestimoRepository emprestimoRepository) {
        this.livroRepository = livroRepository;
        this.usuarioRepository = usuarioRepository;
        this.emprestimoRepository = emprestimoRepository;
    }

    @GetMapping({"/", "/home"})
    public String index(Model model) {
        long totalLivros = livroRepository.count();
        long totalUsuarios = usuarioRepository.count();
        long totalEmprestimos = emprestimoRepository.count();

        model.addAttribute("totalLivros", totalLivros);
        model.addAttribute("totalUsuarios", totalUsuarios);
        model.addAttribute("totalEmprestimos", totalEmprestimos);

        return "index";
    }
}
