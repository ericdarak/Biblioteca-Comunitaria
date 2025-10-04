package com.example.library.controller;

import com.example.library.model.Livro;
import com.example.library.repository.LivroRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/livros")
public class LivroController {
    private final LivroRepository repo;
    public LivroController(LivroRepository repo) { this.repo = repo; }

    @GetMapping
    public String listar(Model m) {
        m.addAttribute("livros", repo.findAll());
        return "livros/lista";
    }

    @GetMapping("/disponiveis")
    public String listarDisponiveis(Model m) {
        m.addAttribute("livros", repo.findByStatus(Livro.Status.DISPONIVEL));
        return "livros/lista";
    }

    @GetMapping("/novo")
    public String novoForm(Model m) {
        m.addAttribute("livro", new Livro());
        return "livros/form";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute Livro livro, BindingResult br) {
        if (br.hasErrors()) return "livros/form";
        if (livro.getStatus() == null) livro.setStatus(Livro.Status.DISPONIVEL);
        repo.save(livro);
        return "redirect:/livros";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model m) {
        m.addAttribute("livro", repo.findById(id).orElseThrow());
        return "livros/form";
    }

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/livros";
    }
}
