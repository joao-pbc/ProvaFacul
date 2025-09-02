package com.example.demo.repository;

import com.example.demo.model.Livro;
import com.example.demo.model.Prateleira;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrateleiraRepository extends JpaRepository<Prateleira, Long> {

    @Query("SELECT pra.livros FROM Prateleira pra WHERE pra.id = :id")
    List<Livro> listarLivros(String id);


    Prateleira getById(@NonNull Long id);
}
