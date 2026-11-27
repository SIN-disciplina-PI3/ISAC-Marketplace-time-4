package com.isac.marketplace.controller;

import com.isac.marketplace.model.Categoria;
import com.isac.marketplace.repository.CategoriaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes do CategoriaController (MockMvc standalone)")
class CategoriaControllerTest {

    @Mock
    private CategoriaRepository categoriaRepository;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new CategoriaController(categoriaRepository)).build();
    }

    @Test
    @DisplayName("GET /api/categorias - Deve listar somente as categorias ativas")
    void deveListarCategoriasAtivas() throws Exception {
        when(categoriaRepository.findByAtivaTrueOrderByNomeAsc()).thenReturn(List.of(
                new Categoria(1L, "Alimentação", true),
                new Categoria(2L, "Artesanato", true)
        ));

        mockMvc.perform(get("/api/categorias"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].nome").value("Alimentação"))
                .andExpect(jsonPath("$[1].ativa").value(true));

        verify(categoriaRepository).findByAtivaTrueOrderByNomeAsc();
    }

    @Test
    @DisplayName("GET /api/categorias - Deve retornar lista vazia quando não há categorias ativas")
    void deveRetornarListaVazia() throws Exception {
        when(categoriaRepository.findByAtivaTrueOrderByNomeAsc()).thenReturn(List.of());

        mockMvc.perform(get("/api/categorias"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }
}
