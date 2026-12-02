package com.isac.marketplace.config;

import com.isac.marketplace.model.Papel;
import com.isac.marketplace.model.Usuario;
import com.isac.marketplace.repository.CategoriaRepository;
import com.isac.marketplace.repository.LojaRepository;
import com.isac.marketplace.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Profile;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;

@Component
@Profile({"dev", "prod"})
@ConditionalOnProperty(name = "app.carga-inicial.habilitada", havingValue = "true", matchIfMissing = true)
public class DataLoader implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    private final DataSource dataSource;
    private final CategoriaRepository categoriaRepository;
    private final UsuarioRepository usuarioRepository;
    private final LojaRepository lojaRepository;
    private final PasswordEncoder passwordEncoder;
    private final String adminEmail;
    private final String adminSenha;

    public DataLoader(
            DataSource dataSource,
            CategoriaRepository categoriaRepository,
            UsuarioRepository usuarioRepository,
            LojaRepository lojaRepository,
            PasswordEncoder passwordEncoder,
            @Value("${app.admin.email:admin@isac.org.br}") String adminEmail,
            @Value("${app.admin.senha:admin123}") String adminSenha
    ) {
        this.dataSource = dataSource;
        this.categoriaRepository = categoriaRepository;
        this.usuarioRepository = usuarioRepository;
        this.lojaRepository = lojaRepository;
        this.passwordEncoder = passwordEncoder;
        this.adminEmail = adminEmail;
        this.adminSenha = adminSenha;
    }

    @Override
    public void run(String... args) {
        if (categoriaRepository.count() == 0) {
            log.info("Banco de dados vazio. Carregando dados iniciais (dados-demo.sql)...");
            try {
                ResourceDatabasePopulator populator = new ResourceDatabasePopulator();
                populator.setSqlScriptEncoding("UTF-8");
                populator.setIgnoreFailedDrops(true);
                populator.setContinueOnError(false);
                populator.addScript(new ClassPathResource("dados-demo.sql"));
                populator.execute(dataSource);
                log.info("Dados iniciais carregados com sucesso!");
            } catch (Exception e) {
                log.error("Erro ao carregar dados iniciais: {}", e.getMessage(), e);
            }
        } else {
            log.info("Banco de dados já contém registros. Pulo da carga inicial para preservar dados permanentes.");
        }

        // Garante a existência do usuário Administrador padrão
        if (usuarioRepository.findByEmail(adminEmail).isEmpty()) {
            Usuario admin = new Usuario();
            admin.setEmail(adminEmail);
            admin.setSenhaHash(passwordEncoder.encode(adminSenha));
            admin.setPapel(Papel.ADMIN);
            admin.setAtivo(true);
            usuarioRepository.save(admin);
            log.info("Usuário ADMIN inicial garantido: {}", adminEmail);
        }

        // Garante a existência do usuário da Tapiocaria da Enseada (Loja 1)
        lojaRepository.findById(1L).ifPresent(loja -> {
            if (loja.getEmail() != null && usuarioRepository.findByEmail(loja.getEmail()).isEmpty()) {
                Usuario lojaUser = new Usuario();
                lojaUser.setEmail(loja.getEmail());
                lojaUser.setSenhaHash(passwordEncoder.encode("loja123"));
                lojaUser.setPapel(Papel.LOJA);
                lojaUser.setLoja(loja);
                lojaUser.setAtivo(true);
                usuarioRepository.save(lojaUser);
                log.info("Usuário LOJA de demonstração garantido: {}", loja.getEmail());
            }
        });
    }
}
