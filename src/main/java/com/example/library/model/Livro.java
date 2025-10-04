package com.example.library.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Livro {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Título não pode ficar vazio")
    private String titulo;

    private String autor;

    private Integer ano;

    @Enumerated(EnumType.STRING)
    private Status status = Status.DISPONIVEL;

    public enum Status { DISPONIVEL, EMPRESTADO }

    // getters e setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public Integer getAno() { return ano; }
    public void setAno(Integer ano) { this.ano = ano; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
}
