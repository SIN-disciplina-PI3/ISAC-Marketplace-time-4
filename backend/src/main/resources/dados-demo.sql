-- Categorias
INSERT INTO categorias (id, nome, ativa) VALUES (1, 'Alimentação', true);
INSERT INTO categorias (id, nome, ativa) VALUES (2, 'Artesanato', true);
INSERT INTO categorias (id, nome, ativa) VALUES (3, 'Agroecologia', true);
INSERT INTO categorias (id, nome, ativa) VALUES (4, 'Serviços', true);
INSERT INTO categorias (id, nome, ativa) VALUES (5, 'Moda e Vestuário', true);

-- Lojas
INSERT INTO lojas (id, nome_fantasia, documento, tipo_documento, categoria, telefone_whatsapp, email, bairro, endereco, plano, status_assinatura, data_vencimento_assinatura, data_cadastro) VALUES
(1, 'Tapiocaria da Enseada', '11222333000181', 'CNPJ', 'Alimentação', '81999990001', 'tapiocaria@isac-demo.local', 'Enseada dos Corais', 'Av. Beira Mar, 120', 'ASSINANTE', 'ATIVA', DATEADD('DAY', 15, CURRENT_TIMESTAMP), CURRENT_TIMESTAMP);

INSERT INTO lojas (id, nome_fantasia, documento, tipo_documento, categoria, telefone_whatsapp, email, bairro, endereco, plano, status_assinatura, data_vencimento_assinatura, data_cadastro) VALUES
(2, 'Artesanato Corais', '52998224725', 'CPF', 'Artesanato', '81999990002', 'artesanato@isac-demo.local', 'Enseada dos Corais', 'Rua das Conchas, 45', 'GRATUITO', 'INATIVA', null, CURRENT_TIMESTAMP);

INSERT INTO lojas (id, nome_fantasia, documento, tipo_documento, categoria, telefone_whatsapp, email, bairro, endereco, plano, status_assinatura, data_vencimento_assinatura, data_cadastro) VALUES
(3, 'Horta Agroecológica Gaibu', '11222333000505', 'CNPJ', 'Agroecologia', '81999990003', 'horta@isac-demo.local', 'Gaibu', 'Sítio Verde, Km 3', 'ASSINANTE', 'PENDENTE', null, CURRENT_TIMESTAMP);

INSERT INTO lojas (id, nome_fantasia, documento, tipo_documento, categoria, telefone_whatsapp, email, bairro, endereco, plano, status_assinatura, data_vencimento_assinatura, data_cadastro) VALUES
(4, 'Reformas e Elétrica Litoral', '11222333001820', 'CNPJ', 'Serviços', '81999990004', 'eletrica@isac-demo.local', 'Paiva', 'Rua Principal, 88', 'ASSINANTE', 'INATIVA', DATEADD('DAY', -5, CURRENT_TIMESTAMP), CURRENT_TIMESTAMP);

INSERT INTO lojas (id, nome_fantasia, documento, tipo_documento, categoria, telefone_whatsapp, email, bairro, endereco, plano, status_assinatura, data_vencimento_assinatura, data_cadastro) VALUES
(5, 'Peixaria Enseada Viva', null, null, 'Alimentação', '81999990005', 'peixaria@isac-demo.local', 'Enseada dos Corais', 'Vila dos Pescadores, Box 2', 'GRATUITO', 'INATIVA', null, CURRENT_TIMESTAMP);

-- Anúncios
INSERT INTO anuncios (id, loja_id, categoria_id, titulo, descricao, preco, bairro, tipo, foto_url, status, disponivel, destaque, data_publicacao, data_expiracao, aviso_expiracao_enviado) VALUES
(1, 1, 1, 'Tapioca Tradicional com Queijo Coalho e Coco', 'Feita na hora com goma fresca e queijo coalho assado.', 12.00, 'Enseada dos Corais', 'PRODUTO', 'https://images.unsplash.com/photo-1598514983318-2f64f8f4796c?w=500', 'ATIVO', true, true, CURRENT_TIMESTAMP, DATEADD('DAY', 15, CURRENT_TIMESTAMP), false);

INSERT INTO anuncios (id, loja_id, categoria_id, titulo, descricao, preco, bairro, tipo, foto_url, status, disponivel, destaque, data_publicacao, data_expiracao, aviso_expiracao_enviado) VALUES
(2, 1, 1, 'Bolo de Rolo Pernambucano Artesanal (500g)', 'Massa fina tradicional recheada com goiabada cascão cremosa.', 25.00, 'Enseada dos Corais', 'PRODUTO', 'https://images.unsplash.com/photo-1578985545062-69928b1d9587?w=500', 'ATIVO', true, true, CURRENT_TIMESTAMP, DATEADD('DAY', 15, CURRENT_TIMESTAMP), false);

INSERT INTO anuncios (id, loja_id, categoria_id, titulo, descricao, preco, bairro, tipo, foto_url, status, disponivel, destaque, data_publicacao, data_expiracao, aviso_expiracao_enviado) VALUES
(3, 1, 1, 'Cuscuz Nordestino com Carne de Sol na Manteiga de Garrafa', 'Porção individual bem servida com tempero caseiro.', 18.00, 'Enseada dos Corais', 'PRODUTO', 'https://images.unsplash.com/photo-1546069901-ba9599a7e63c?w=500', 'ATIVO', true, true, CURRENT_TIMESTAMP, DATEADD('DAY', 15, CURRENT_TIMESTAMP), false);

INSERT INTO anuncios (id, loja_id, categoria_id, titulo, descricao, preco, bairro, tipo, foto_url, status, disponivel, destaque, data_publicacao, data_expiracao, aviso_expiracao_enviado) VALUES
(4, 1, 1, 'Tapioca Especial de Frango com Queijo e Catupiry', 'Recheio farto de peito de frango desfiado temperado.', 15.00, 'Enseada dos Corais', 'PRODUTO', 'https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?w=500', 'ATIVO', true, true, CURRENT_TIMESTAMP, DATEADD('DAY', 15, CURRENT_TIMESTAMP), false);

INSERT INTO anuncios (id, loja_id, categoria_id, titulo, descricao, preco, bairro, tipo, foto_url, status, disponivel, destaque, data_publicacao, data_expiracao, aviso_expiracao_enviado) VALUES
(5, 2, 2, 'Luminária Rústica em Conchas e Fibras Naturais', 'Peça única decorativa feita à mão com materiais coletados na praia.', 45.00, 'Enseada dos Corais', 'PRODUTO', 'https://images.unsplash.com/photo-1513519245088-0e12902e5a38?w=500', 'ATIVO', true, false, CURRENT_TIMESTAMP, DATEADD('DAY', 15, CURRENT_TIMESTAMP), false);

INSERT INTO anuncios (id, loja_id, categoria_id, titulo, descricao, preco, bairro, tipo, foto_url, status, disponivel, destaque, data_publicacao, data_expiracao, aviso_expiracao_enviado) VALUES
(6, 2, 2, 'Bolsa de Palha Trançada à Mão', 'Bolsa artesanal estilosa, acabamento resistente e sustentável.', 60.00, 'Enseada dos Corais', 'PRODUTO', 'https://images.unsplash.com/photo-1590874103328-eac38a683ce7?w=500', 'ATIVO', true, false, CURRENT_TIMESTAMP, DATEADD('DAY', 15, CURRENT_TIMESTAMP), false);

INSERT INTO anuncios (id, loja_id, categoria_id, titulo, descricao, preco, bairro, tipo, foto_url, status, disponivel, destaque, data_publicacao, data_expiracao, aviso_expiracao_enviado) VALUES
(7, 3, 3, 'Cesta de Verduras Orgânicas da Semana', 'Alface, rúcula, coentro, couve e cheiro verde colhidos no dia.', 35.00, 'Gaibu', 'PRODUTO', 'https://images.unsplash.com/photo-1610348725531-843dff563e2c?w=500', 'PAUSADO', true, false, CURRENT_TIMESTAMP, DATEADD('DAY', 15, CURRENT_TIMESTAMP), false);

INSERT INTO anuncios (id, loja_id, categoria_id, titulo, descricao, preco, bairro, tipo, foto_url, status, disponivel, destaque, data_publicacao, data_expiracao, aviso_expiracao_enviado) VALUES
(8, 3, 3, 'Mel Puro de Abelhas Nativas (500ml)', 'Produção agroecológica sem agrotóxicos ou aditivos.', 28.00, 'Gaibu', 'PRODUTO', 'https://images.unsplash.com/photo-1587049352846-4a222e784d38?w=500', 'PAUSADO', true, false, CURRENT_TIMESTAMP, DATEADD('DAY', 15, CURRENT_TIMESTAMP), false);

INSERT INTO anuncios (id, loja_id, categoria_id, titulo, descricao, preco, bairro, tipo, foto_url, status, disponivel, destaque, data_publicacao, data_expiracao, aviso_expiracao_enviado) VALUES
(9, 4, 4, 'Serviço de Manutenção Elétrica e Instalações', 'Consertos em geral, troca de fiação, disjuntores e chuveiros.', 120.00, 'Paiva', 'SERVICO', null, 'PAUSADO', true, false, CURRENT_TIMESTAMP, DATEADD('DAY', -2, CURRENT_TIMESTAMP), true);

INSERT INTO anuncios (id, loja_id, categoria_id, titulo, descricao, preco, bairro, tipo, foto_url, status, disponivel, destaque, data_publicacao, data_expiracao, aviso_expiracao_enviado) VALUES
(10, 4, 4, 'Pintura e Reparo de Paredes', 'Orçamento sem compromisso para casas e apartamentos no litoral.', 250.00, 'Paiva', 'SERVICO', null, 'PAUSADO', true, false, CURRENT_TIMESTAMP, DATEADD('DAY', -2, CURRENT_TIMESTAMP), true);

INSERT INTO anuncios (id, loja_id, categoria_id, titulo, descricao, preco, bairro, tipo, foto_url, status, disponivel, destaque, data_publicacao, data_expiracao, aviso_expiracao_enviado) VALUES
(11, 5, 1, 'Peixe Vermelho Fresco do Dia (Kg)', 'Pescado fresco direto dos pescadores de Enseada dos Corais.', 38.00, 'Enseada dos Corais', 'PRODUTO', 'https://images.unsplash.com/photo-1534482421-64566f976cfa?w=500', 'ATIVO', true, false, CURRENT_TIMESTAMP, DATEADD('DAY', 15, CURRENT_TIMESTAMP), false);

INSERT INTO anuncios (id, loja_id, categoria_id, titulo, descricao, preco, bairro, tipo, foto_url, status, disponivel, destaque, data_publicacao, data_expiracao, aviso_expiracao_enviado) VALUES
(12, 5, 1, 'Camarão Médio Fresco Limpo (Kg)', 'Tratado, pronto para preparo.', 55.00, 'Enseada dos Corais', 'PRODUTO', 'https://images.unsplash.com/photo-1565680018434-b513d5e5fd47?w=500', 'PAUSADO', true, false, CURRENT_TIMESTAMP, DATEADD('DAY', 15, CURRENT_TIMESTAMP), false);

INSERT INTO anuncios (id, loja_id, categoria_id, titulo, descricao, preco, bairro, tipo, foto_url, status, disponivel, destaque, data_publicacao, data_expiracao, aviso_expiracao_enviado) VALUES
(13, 2, 2, 'Kit de Porta Copos Artesanais', 'Kit com 6 unidades em macramê artesanal.', 25.00, 'Enseada dos Corais', 'PRODUTO', null, 'PAUSADO', true, false, CURRENT_TIMESTAMP, DATEADD('DAY', 15, CURRENT_TIMESTAMP), false);

INSERT INTO anuncios (id, loja_id, categoria_id, titulo, descricao, preco, bairro, tipo, foto_url, status, disponivel, destaque, data_publicacao, data_expiracao, aviso_expiracao_enviado) VALUES
(14, 1, 1, 'Suco Natural de Graviola (500ml)', 'Fruta fresca colhida no pomar.', 8.00, 'Enseada dos Corais', 'PRODUTO', null, 'ATIVO', true, true, CURRENT_TIMESTAMP, DATEADD('DAY', 15, CURRENT_TIMESTAMP), false);

INSERT INTO anuncios (id, loja_id, categoria_id, titulo, descricao, preco, bairro, tipo, foto_url, status, disponivel, destaque, data_publicacao, data_expiracao, aviso_expiracao_enviado) VALUES
(15, 1, 1, 'Açaí na Tigela com Banana e Granola', 'Tigela de 400ml bem servida.', 16.00, 'Enseada dos Corais', 'PRODUTO', null, 'ATIVO', true, true, CURRENT_TIMESTAMP, DATEADD('DAY', 15, CURRENT_TIMESTAMP), false);

-- Eventos (ações reais divulgadas no site oficial do ISAC: isac-instituto.org.br)
INSERT INTO eventos (id, titulo, descricao, local, data_inicio, data_fim, publicado) VALUES
(1, '1ª Ação Ambiental – Setor IV de Enseada dos Corais', 'Plantio de 100 sementes de árvores nativas da Mata Atlântica com a participação da comunidade.', 'Setor IV, Enseada dos Corais', TIMESTAMP '2025-11-30 09:00:00', TIMESTAMP '2025-11-30 12:00:00', true);

INSERT INTO eventos (id, titulo, descricao, local, data_inicio, data_fim, publicado) VALUES
(2, 'Participação do Setor IV no Comitê Comunitário da RNEST', 'Participação da comunidade do Setor IV de Enseada dos Corais no Comitê Comunitário da RNEST, divulgada pelo ISAC.', 'Cabo de Santo Agostinho', TIMESTAMP '2026-06-30 09:00:00', TIMESTAMP '2026-06-30 12:00:00', true);

INSERT INTO eventos (id, titulo, descricao, local, data_inicio, data_fim, publicado) VALUES
(3, 'Vet nos Bairros em Enseada dos Corais', 'Ação em parceria com outras entidades que somou mais de 100 atendimentos na comunidade.', 'Enseada dos Corais', TIMESTAMP '2026-07-14 08:00:00', TIMESTAMP '2026-07-14 14:00:00', true);

-- Conteúdos
INSERT INTO conteudos (id, chave, titulo, corpo_markdown, atualizado_em) VALUES
(1, 'sobre', 'Sobre o ISAC', 'O **ISAC (Instituto Social e Ambiental do Cabo)** é uma organização sem fins lucrativos que atua na **defesa do meio ambiente** e na **promoção de direitos sociais**, com foco em sustentabilidade, educação ambiental e cidadania ativa no **Cabo de Santo Agostinho (PE)**. A sede fica no Setor IV de **Enseada dos Corais**.

O instituto atua em quatro frentes: **Educação Ambiental**, para inspirar novas gerações a cuidar da natureza; **Projetos de Reflorestamento**, para reconstruir a Mata Atlântica com a comunidade; **Inclusão Social**, com oportunidades, dignidade e participação nas causas ambientais; e **Defesa de Políticas Públicas** que protejam a terra, a água e as pessoas do Cabo.

O **ISAC Marketplace** soma a esse trabalho como uma vitrine comunitária, no site e no WhatsApp, para quem produz e vende na região.', CURRENT_TIMESTAMP);

INSERT INTO conteudos (id, chave, titulo, corpo_markdown, atualizado_em) VALUES
(2, 'agricultura', 'Agricultura Familiar e Meio Ambiente', 'O ISAC fomenta a agroecologia costeira e a soberania alimentar das comunidades do Cabo de Santo Agostinho.

Através de hortas comunitárias, sistemas agroflorestais e feiras locais, conectamos pequenos agricultores e pescadores artesanais diretamente com moradores e visitantes.

Nossos projetos promovem o não uso de agrotóxicos, a preservação de nascentes, o reflorestamento de restingas e a valorização da produção sustentável regional.', CURRENT_TIMESTAMP);

INSERT INTO conteudos (id, chave, titulo, corpo_markdown, atualizado_em) VALUES
(3, 'como-anunciar', 'Como Anunciar no ISAC Marketplace', 'Divulgue seus produtos e serviços na vitrine colaborativa do Cabo de Santo Agostinho!

- **Plano Gratuito:** Cadastre até 2 anúncios ativos sem nenhum custo, gerencie pelo site ou WhatsApp.
- **Plano Assinante:** Anúncios ilimitados, destaque visual nas buscas da vitrine e suporte prioritário por uma contribuição simbólica que apoia diretamente os projetos socioambientais do ISAC.
- **Pelo WhatsApp:** Envie uma mensagem com /anunciar para nosso bot e publique em menos de 2 minutos!', CURRENT_TIMESTAMP);

ALTER TABLE categorias ALTER COLUMN id RESTART WITH 100;
ALTER TABLE lojas ALTER COLUMN id RESTART WITH 100;
ALTER TABLE anuncios ALTER COLUMN id RESTART WITH 100;
ALTER TABLE eventos ALTER COLUMN id RESTART WITH 100;
ALTER TABLE conteudos ALTER COLUMN id RESTART WITH 100;