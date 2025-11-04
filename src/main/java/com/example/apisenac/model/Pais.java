package com.example.apisenac.model;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Table(name="paises")
public class Pais {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    private long codigo;

    private String nome;


    public Pais(String nome){
        this.nome = nome;
    }

    public Long getCodigo() {
        return codigo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
    public Pais() {

    }
}
