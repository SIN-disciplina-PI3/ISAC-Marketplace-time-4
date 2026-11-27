package com.isac.marketplace.controller;

import com.isac.marketplace.model.Evento;
import com.isac.marketplace.repository.EventoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * O EventoRepository é um MOCK (objeto falso criado pelo Mockito).
 * Com when(...).thenReturn(...) criamos um STUB: uma resposta pronta,
 * para testar o controller sem precisar de banco de dados.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Testes do EventoController (MockMvc standalone)")
class EventoControllerTest {

    @Mock
    private EventoRepository eventoRepository;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new EventoController(eventoRepository)).build();
    }

    private Evento evento(Long id, String titulo, String local) {
        Evento e = new Evento();
        e.setId(id);
        e.setTitulo(titulo);
        e.setLocal(local);
        e.setDataInicio(LocalDateTime.of(2026, 12, 5, 9, 0));
        e.setPublicado(true);
        return e;
    }

    @Test
    @DisplayName("GET /api/eventos - Deve listar os eventos publicados na ordem do repositório")
    void deveListarEventosPublicados() throws Exception {
        when(eventoRepository.findByPublicadoTrueOrderByDataInicioAsc()).thenReturn(List.of(
                evento(1L, "Feira Agroecológica", "Praça de Gaibu"),
                evento(2L, "Mutirão de Limpeza da Praia", "Enseada dos Corais")
        ));

        mockMvc.perform(get("/api/eventos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].titulo").value("Feira Agroecológica"))
                .andExpect(jsonPath("$[1].local").value("Enseada dos Corais"));

        verify(eventoRepository).findByPublicadoTrueOrderByDataInicioAsc();
    }

    @Test
    @DisplayName("GET /api/eventos - Deve retornar lista vazia quando não há eventos")
    void deveRetornarListaVazia() throws Exception {
        when(eventoRepository.findByPublicadoTrueOrderByDataInicioAsc()).thenReturn(List.of());

        mockMvc.perform(get("/api/eventos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }
}
