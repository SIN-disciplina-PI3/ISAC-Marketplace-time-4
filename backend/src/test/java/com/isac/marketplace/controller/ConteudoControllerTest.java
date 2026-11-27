package com.isac.marketplace.controller;

import com.isac.marketplace.exception.GlobalExceptionHandler;
import com.isac.marketplace.model.Conteudo;
import com.isac.marketplace.repository.ConteudoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes do ConteudoController (MockMvc standalone)")
class ConteudoControllerTest {

    @Mock
    private ConteudoRepository conteudoRepository;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new ConteudoController(conteudoRepository))
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    @DisplayName("GET /api/conteudos/{chave} - Deve retornar o conteúdo institucional existente")
    void deveRetornarConteudoExistente() throws Exception {
        Conteudo sobre = new Conteudo("sobre", "Sobre o ISAC", "O ISAC atua no Cabo de Santo Agostinho.");
        when(conteudoRepository.findByChave("sobre")).thenReturn(Optional.of(sobre));

        mockMvc.perform(get("/api/conteudos/sobre"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.chave").value("sobre"))
                .andExpect(jsonPath("$.titulo").value("Sobre o ISAC"));
    }

    @Test
    @DisplayName("GET /api/conteudos/{chave} - Deve retornar 404 quando a chave não existe")
    void deveRetornar404QuandoChaveNaoExiste() throws Exception {
        when(conteudoRepository.findByChave("inexistente")).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/conteudos/inexistente"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.codigo").value("CONTEUDO_NAO_ENCONTRADO"));
    }
}
