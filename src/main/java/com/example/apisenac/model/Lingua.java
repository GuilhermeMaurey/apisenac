package com.example.apisenac.model;

import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
@Table(name="linguas")
public class Lingua {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    private Long codigo;

    private String nome;


    public Lingua(Long codigo, String nome){
        this.nome = nome;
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

    public Lingua() {

    }
}
