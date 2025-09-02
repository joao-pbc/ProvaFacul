package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Setter
@Getter
@Table(name = "prateleira")
public class Prateleira {

    @Id
    @GeneratedValue
    private Long id;

    @Column
    @OneToMany(targetEntity = Livro.class)
    private List<Livro> livros;

    @Column(nullable = false)
    private String categoria;

}
