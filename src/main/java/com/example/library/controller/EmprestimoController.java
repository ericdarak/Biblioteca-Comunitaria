package com.example.library.controller;

import com.example.library.model.Emprestimo;
import com.example.library.model.Livro;
import com.example.library.repository.EmprestimoRepository;
import com.example.library.repository.LivroRepository;
import com.example.library.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@Controller
@RequestMapping("/emprestimos")
public class EmprestimoController {
    private final EmprestimoRepository emprestimoRepo;
    private final LivroRepository livroRepo;
    private final UsuarioRepository usuarioRepo;

    public EmprestimoController(EmprestimoRepository emprestimoRepo, LivroRepository livroRepo, UsuarioRepository usuarioRepo) {
        this.emprestimoRepo = emprestimoRepo;
        this.livroRepo = livroRepo;
        this.usuarioRepo = usuarioRepo;
    }

    @GetMapping
    public String listarAtivos(Model m) {
        m.addAttribute("emprestimos", emprestimoRepo.findByDataDevolucaoIsNull());
        return "emprestimos/lista";
    }

    @GetMapping("/novo")
    public String novoForm(Model m) {
        Emprestimo e = new Emprestimo();
        e.setDataRetirada(LocalDate.now());
        m.addAttribute("emprestimo", e);
        m.addAttribute("livros", livroRepo.findByStatus(Livro.Status.DISPONIVEL));
        m.addAttribute("usuarios", usuarioRepo.findAll());
        return "emprestimos/form";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute Emprestimo emprestimo, BindingResult br, Model m) {
        // validações adicionais: devolução prevista após retirada
        if (emprestimo.getDataRetirada() != null && emprestimo.getDataPrevistaDevolucao() != null) {
            if (!emprestimo.getDataPrevistaDevolucao().isAfter(emprestimo.getDataRetirada())) {
                br.rejectValue("dataPrevistaDevolucao", "error.emprestimo", "Data prevista deve ser posterior à retirada");
            }
        }
        if (br.hasErrors()) {
            m.addAttribute("livros", livroRepo.findByStatus(Livro.Status.DISPONIVEL));
            m.addAttribute("usuarios", usuarioRepo.findAll());
            return "emprestimos/form";
        }
        // marcar livro como emprestado
        Livro livro = livroRepo.findById(emprestimo.getLivro().getId()).orElseThrow();
        livro.setStatus(Livro.Status.EMPRESTADO);
        livroRepo.save(livro);

        emprestimo.setLivro(livro);
        emprestimoRepo.save(emprestimo);
        return "redirect:/emprestimos";
    }

    @PostMapping("/devolver/{id}")
    public String devolver(@PathVariable Long id) {
        Emprestimo e = emprestimoRepo.findById(id).orElseThrow();
        e.setDataDevolucao(LocalDate.now());
        emprestimoRepo.save(e);

        Livro livro = e.getLivro();
        livro.setStatus(Livro.Status.DISPONIVEL);
        livroRepo.save(livro);
        return "redirect:/emprestimos";
    }
}
