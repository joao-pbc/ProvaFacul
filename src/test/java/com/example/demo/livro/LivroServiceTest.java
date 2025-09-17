package com.example.demo.livro;

import com.example.demo.model.Livro;
import com.example.demo.repository.LivroRepository;
import com.example.demo.service.LivroService;
import com.example.demo.service.PrateleiraService;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class LivroServiceTest {

    @InjectMocks
    private LivroService livroService;

    @Mock
    private LivroRepository livroRepository;

    @Mock
    private PrateleiraService prateleiraService;

    @Nested
    class SalvarLivroTest {
        // Testes para o método salvarLivro
        void testDeveriaSalvarLivroComSucesso() {
            // Arrange
            Livro livro = new Livro();
            livro.setTitulo("Título Exemplo");
            livro.setIsbn("1234567890");

            when(livroRepository.findByIsbn(livro.getIsbn()))
                    .thenReturn(java.util.Optional.empty());
            doNothing().when(livroRepository)
                    .save(livro);
            // Act
            Livro resultado = livroService.salvarLivro(livro);

            // Assert

        }
    }
}
