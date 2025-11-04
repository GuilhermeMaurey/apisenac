package com.example.apisenac.model;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Table(name="editoras")
public class Editora {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long codigo;
    private String nome;

    public Editora(Long codigo, String nome) {
        this.nome = nome;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Long getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public Editora() {
    }
}
