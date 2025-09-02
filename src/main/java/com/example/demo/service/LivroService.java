package com.example.demo.service;


import com.example.demo.model.Livro;
import com.example.demo.model.Prateleira;
import com.example.demo.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private PrateleiraService prateleiraService;

    public Livro salvarLivro(Livro livro) {
        if (livro == null) {
            throw new IllegalArgumentException("Livro não pode ser nulo");
        }

        if (livro.getTitulo() == null || livro.getTitulo().trim().isEmpty()) {
            throw new IllegalArgumentException("Título é obrigatório");
        }

        if (livro.getIsbn() == null || livro.getIsbn().trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN é obrigatório");
        }

        // Verificar se ISBN já existe
        Optional<Livro> livroExistente = livroRepository.findByIsbn(livro.getIsbn());
        if (livroExistente.isPresent()) {
            throw new IllegalArgumentException("ISBN já existe no sistema");
        }

        return livroRepository.save(livro);
    }

    public Optional<Livro> buscarPorId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID deve ser um número positivo");
        }
        return livroRepository.findById(id);
    }

    public Optional<Livro> buscarPorIsbn(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN não pode ser vazio");
        }
        return livroRepository.findByIsbn(isbn);
    }

    public List<Livro> buscarPorAutor(String autor) {
        if (autor == null || autor.trim().isEmpty()) {
            return List.of();
        }
        return livroRepository.findByAutorContainingIgnoreCase(autor);
    }

    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }

    public List<Livro> listarDisponiveis() {
        return livroRepository.findLivrosDisponiveis();
    }

    public boolean isLivroDisponível(String id) {
        return livroRepository.findLivrosDisponiveis(id);
    }

    public boolean emprestarLivro(Long id) {
        Optional<Livro> livroOpt = livroRepository.findById(id);

        if (livroOpt.isEmpty()) {
            throw new IllegalArgumentException("Livro não encontrado");
        }

        Livro livro = livroOpt.get();

        if (!livro.isDisponivel()) {
            return false; // Livro já emprestado
        }

        livro.setDisponivel(false);
        livroRepository.save(livro);
        return true;
    }

    public boolean devolverLivro(Long id) {
        Optional<Livro> livroOpt = livroRepository.findById(id);

        if (livroOpt.isEmpty()) {
            throw new IllegalArgumentException("Livro não encontrado");
        }

        Livro livro = livroOpt.get();

        if (livro.isDisponivel()) {
            return false; // Livro já estava disponível
        }

        livro.setDisponivel(true);
        livroRepository.save(livro);
        return true;
    }

    public void deletarLivro(Long id) {
        if (!livroRepository.existsById(id)) {
            throw new IllegalArgumentException("Livro não encontrado");
        }
        livroRepository.deleteById(id);
    }

    public Prateleira getPrateleiraByLivro(Livro livro) {
        return prateleiraService.getById(livro.getId());
    }
}
