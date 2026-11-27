package com.isac.marketplace.controller;

import com.isac.marketplace.exception.GlobalExceptionHandler;
import com.isac.marketplace.exception.RecursoNaoEncontradoException;
import com.isac.marketplace.model.Anuncio;
import com.isac.marketplace.model.Loja;
import com.isac.marketplace.model.StatusAnuncio;
import com.isac.marketplace.service.AnuncioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes do AnuncioPublicoController (MockMvc standalone)")
class AnuncioPublicoControllerTest {

    @Mock
    private AnuncioService anuncioService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new AnuncioPublicoController(anuncioService))
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    private Anuncio anuncioTapioca() {
        Loja loja = new Loja();
        loja.setId(5L);
        loja.setNomeFantasia("Tapiocaria da Enseada");
        loja.setTelefoneWhatsapp("81999990001");

        Anuncio anuncio = new Anuncio();
        anuncio.setId(1L);
        anuncio.setLoja(loja);
        anuncio.setTitulo("Tapioca com Queijo Coalho");
        anuncio.setPreco(new BigDecimal("12.00"));
        anuncio.setStatus(StatusAnuncio.ATIVO);
        anuncio.setDisponivel(true);
        return anuncio;
    }

    @Test
    @DisplayName("GET /api/anuncios/{id} - Deve retornar o anúncio com dados da loja e link do WhatsApp")
    void deveRetornarAnuncioPorId() throws Exception {
        when(anuncioService.buscarPorId(1L)).thenReturn(anuncioTapioca());

        mockMvc.perform(get("/api/anuncios/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.titulo").value("Tapioca com Queijo Coalho"))
                .andExpect(jsonPath("$.nomeLoja").value("Tapiocaria da Enseada"))
                .andExpect(jsonPath("$.linkWaMe").value(containsString("wa.me/")));
    }

    @Test
    @DisplayName("GET /api/produtos/{id} - Rota alternativa deve retornar o mesmo anúncio")
    void deveAceitarRotaAlternativaProdutos() throws Exception {
        when(anuncioService.buscarPorId(1L)).thenReturn(anuncioTapioca());

        mockMvc.perform(get("/api/produtos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Tapioca com Queijo Coalho"));
    }

    @Test
    @DisplayName("GET /api/anuncios/{id} - Deve retornar 404 quando o anúncio não existe")
    void deveRetornar404QuandoAnuncioNaoExiste() throws Exception {
        when(anuncioService.buscarPorId(99L)).thenThrow(
                new RecursoNaoEncontradoException("ANUNCIO_NAO_ENCONTRADO", "Anúncio com ID 99 não encontrado."));

        mockMvc.perform(get("/api/anuncios/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.codigo").value("ANUNCIO_NAO_ENCONTRADO"));
    }
}
