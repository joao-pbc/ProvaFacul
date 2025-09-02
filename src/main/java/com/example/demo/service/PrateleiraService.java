package com.example.demo.service;

import com.example.demo.model.Livro;
import com.example.demo.model.Prateleira;
import com.example.demo.repository.PrateleiraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrateleiraService {

    @Autowired
    private PrateleiraRepository repository;

    public List<Livro> listarLivro(String id){
        return repository.listarLivros(id);
    }

    public Prateleira getById(Long id){
        return repository.getById(id);
    }

}
