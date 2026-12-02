package com.isac.marketplace.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import javax.sql.DataSource;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/**
 * Configuração do DataSource para o perfil "prod" (Render PostgreSQL / Supabase).
 * Aceita tanto a variável DATABASE_URL no formato nativo do Render
 * (postgresql://usuario:senha@host/banco) quanto SPRING_DATASOURCE_URL (jdbc:postgresql://...).
 */
@Configuration
@Profile("prod")
public class ProdDataSourceConfig {

    private static final Logger log = LoggerFactory.getLogger(ProdDataSourceConfig.class);

    public record DadosConexao(String jdbcUrl, String username, String password) {}

    @Bean
    public DataSource dataSource(
            @Value("${DATABASE_URL:}") String databaseUrl,
            @Value("${spring.datasource.url:jdbc:postgresql://localhost:5432/isacdb}") String datasourceUrl,
            @Value("${spring.datasource.username:postgres}") String datasourceUsername,
            @Value("${spring.datasource.password:postgres}") String datasourcePassword,
            @Value("${spring.datasource.hikari.maximum-pool-size:5}") int maxPoolSize
    ) {
        DadosConexao conexao = resolverConexao(databaseUrl, datasourceUrl, datasourceUsername, datasourcePassword);
        log.info("Inicializando DataSource PostgreSQL (prod): {}", conexao.jdbcUrl());

        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(conexao.jdbcUrl());
        config.setUsername(conexao.username());
        config.setPassword(conexao.password());
        config.setDriverClassName("org.postgresql.Driver");
        config.setMaximumPoolSize(maxPoolSize);
        config.setMinimumIdle(1);
        config.setConnectionTimeout(20_000);
        return new HikariDataSource(config);
    }

    public static DadosConexao resolverConexao(
            String databaseUrl,
            String datasourceUrl,
            String fallbackUser,
            String fallbackPassword
    ) {
        String candidata = (databaseUrl != null && !databaseUrl.isBlank())
                ? databaseUrl.trim()
                : (datasourceUrl != null ? datasourceUrl.trim() : "");

        String semJdbc = candidata.startsWith("jdbc:") ? candidata.substring(5) : candidata;

        if (semJdbc.startsWith("postgresql://") || semJdbc.startsWith("postgres://")) {
            int idxScheme = semJdbc.indexOf("://");
            String resto = semJdbc.substring(idxScheme + 3);

            String query = "";
            int idxQuery = resto.indexOf('?');
            if (idxQuery != -1) {
                query = resto.substring(idxQuery);
                resto = resto.substring(0, idxQuery);
            }

            String authority;
            String caminhoBanco;
            int idxSlash = resto.indexOf('/');
            if (idxSlash != -1) {
                authority = resto.substring(0, idxSlash);
                caminhoBanco = resto.substring(idxSlash);
            } else {
                authority = resto;
                caminhoBanco = "/postgres";
            }

            String usuario = fallbackUser;
            String senha = fallbackPassword;
            String hostPort = authority;

            int idxAt = authority.lastIndexOf('@');
            if (idxAt != -1) {
                String userInfo = authority.substring(0, idxAt);
                hostPort = authority.substring(idxAt + 1);

                int idxColon = userInfo.indexOf(':');
                if (idxColon != -1) {
                    usuario = decodificarComponenteUrl(userInfo.substring(0, idxColon));
                    senha = decodificarComponenteUrl(userInfo.substring(idxColon + 1));
                } else {
                    usuario = decodificarComponenteUrl(userInfo);
                }
            }

            if (!possuiPortaExplicita(hostPort)) {
                hostPort = hostPort + ":5432";
            }

            // Conexões externas do Render (.render.com) exigem SSL obrigatoriamente
            if (hostPort.contains(".render.com") && !query.contains("sslmode=")) {
                query = query.isEmpty() ? "?sslmode=require" : query + "&sslmode=require";
            }

            String jdbcUrl = "jdbc:postgresql://" + hostPort + caminhoBanco + query;
            return new DadosConexao(jdbcUrl, usuario, senha);
        }

        return new DadosConexao(candidata, fallbackUser, fallbackPassword);
    }

    private static boolean possuiPortaExplicita(String hostPort) {
        int ultimoDoisPontos = hostPort.lastIndexOf(':');
        int fechaIpv6 = hostPort.lastIndexOf(']');
        return ultimoDoisPontos > fechaIpv6;
    }

    private static String decodificarComponenteUrl(String valor) {
        if (valor == null) return null;
        return URLDecoder.decode(valor.replace("+", "%2B"), StandardCharsets.UTF_8);
    }
}
