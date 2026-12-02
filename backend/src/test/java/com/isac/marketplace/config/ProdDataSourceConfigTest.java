package com.isac.marketplace.config;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Testes de Conversão de Conexão PostgreSQL em Produção (Render / Supabase)")
class ProdDataSourceConfigTest {

    @Test
    @DisplayName("Deve converter Internal Database URL do Render (sem porta explícita) para JDBC")
    void deveConverterInternalUrlDoRenderSemPorta() {
        ProdDataSourceConfig.DadosConexao resultado = ProdDataSourceConfig.resolverConexao(
                "postgresql://isac_user:SenhaForte123@dpg-cv123456-a/isac_marketplace",
                "jdbc:postgresql://localhost:5432/isacdb",
                "postgres",
                "postgres"
        );

        assertEquals("jdbc:postgresql://dpg-cv123456-a:5432/isac_marketplace", resultado.jdbcUrl());
        assertEquals("isac_user", resultado.username());
        assertEquals("SenhaForte123", resultado.password());
    }

    @Test
    @DisplayName("Deve adicionar sslmode=require automaticamente na External Database URL do Render")
    void deveAdicionarSslAutomaticamenteEmUrlExternaDoRender() {
        ProdDataSourceConfig.DadosConexao resultado = ProdDataSourceConfig.resolverConexao(
                "postgresql://isac_user:Senha123@dpg-cv123456-a.oregon-postgres.render.com/isac_marketplace",
                "",
                "postgres",
                "postgres"
        );

        assertEquals(
                "jdbc:postgresql://dpg-cv123456-a.oregon-postgres.render.com:5432/isac_marketplace?sslmode=require",
                resultado.jdbcUrl()
        );
        assertEquals("isac_user", resultado.username());
        assertEquals("Senha123", resultado.password());
    }

    @Test
    @DisplayName("Deve converter External Database URL com postgres://, porta, SSL e caracteres codificados")
    void deveConverterExternalUrlComPortaESsl() {
        ProdDataSourceConfig.DadosConexao resultado = ProdDataSourceConfig.resolverConexao(
                "postgres://isac_user:s%40nha%231+2@dpg-cv123456-a.oregon-postgres.render.com:5432/isac_marketplace?sslmode=require",
                "",
                "postgres",
                "postgres"
        );

        assertEquals(
                "jdbc:postgresql://dpg-cv123456-a.oregon-postgres.render.com:5432/isac_marketplace?sslmode=require",
                resultado.jdbcUrl()
        );
        assertEquals("isac_user", resultado.username());
        assertEquals("s@nha#1+2", resultado.password());
    }

    @Test
    @DisplayName("Deve aceitar URL formato Render mesmo se colada em SPRING_DATASOURCE_URL")
    void deveConverterQuandoColadaEmSpringDatasourceUrl() {
        ProdDataSourceConfig.DadosConexao resultado = ProdDataSourceConfig.resolverConexao(
                "",
                "postgresql://render_admin:segredo@dpg-xyz-a/meu_banco",
                "postgres",
                "postgres"
        );

        assertEquals("jdbc:postgresql://dpg-xyz-a:5432/meu_banco", resultado.jdbcUrl());
        assertEquals("render_admin", resultado.username());
        assertEquals("segredo", resultado.password());
    }

    @Test
    @DisplayName("Deve preservar SPRING_DATASOURCE_URL padrão JDBC quando DATABASE_URL não estiver definida")
    void devePreservarJdbcPadraoQuandoSemDatabaseUrl() {
        ProdDataSourceConfig.DadosConexao resultado = ProdDataSourceConfig.resolverConexao(
                "",
                "jdbc:postgresql://aws-0-sa-east-1.pooler.supabase.com:6543/postgres",
                "postgres.abcdef",
                "senhaSupabase"
        );

        assertEquals("jdbc:postgresql://aws-0-sa-east-1.pooler.supabase.com:6543/postgres", resultado.jdbcUrl());
        assertEquals("postgres.abcdef", resultado.username());
        assertEquals("senhaSupabase", resultado.password());
    }
}
