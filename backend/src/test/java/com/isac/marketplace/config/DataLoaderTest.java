package com.isac.marketplace.config;

import com.isac.marketplace.model.Papel;
import com.isac.marketplace.model.Usuario;
import com.isac.marketplace.repository.CategoriaRepository;
import com.isac.marketplace.repository.LojaRepository;
import com.isac.marketplace.repository.UsuarioRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import javax.sql.DataSource;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes Unitários do DataLoader (Carga Inicial e Preservação de Dados em Prod)")
class DataLoaderTest {

    @Mock
    private DataSource dataSource;

    @Mock
    private CategoriaRepository categoriaRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private LojaRepository lojaRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Test
    @DisplayName("Não deve executar dados-demo.sql quando o banco já possui categorias (preserva dados em prod)")
    void naoDeveSobrescreverBancoJaPopulado() throws Exception {
        when(categoriaRepository.count()).thenReturn(5L);
        when(usuarioRepository.findByEmail("admin@isac.org.br")).thenReturn(Optional.empty());
        when(passwordEncoder.encode("senhaForte")).thenReturn("hash_admin");
        when(lojaRepository.findById(1L)).thenReturn(Optional.empty());

        DataLoader loader = new DataLoader(
                dataSource,
                categoriaRepository,
                usuarioRepository,
                lojaRepository,
                passwordEncoder,
                "admin@isac.org.br",
                "senhaForte"
        );

        loader.run();

        // Garante que nenhuma conexão SQL direta foi aberta pelo populator
        verifyNoInteractions(dataSource);

        // Mas ainda garante a existência do usuário ADMIN
        ArgumentCaptor<Usuario> captor = ArgumentCaptor.forClass(Usuario.class);
        verify(usuarioRepository).save(captor.capture());
        assertEquals("admin@isac.org.br", captor.getValue().getEmail());
        assertEquals(Papel.ADMIN, captor.getValue().getPapel());
        assertTrue(captor.getValue().getAtivo());
    }
}
