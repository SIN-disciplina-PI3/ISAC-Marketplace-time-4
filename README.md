# ISAC Marketplace

> **Marketplace Comunitário e Conversacional do Instituto Social e Ambiental do Cabo (ISAC)**, em Cabo de Santo Agostinho – PE.
> Desenvolvido para apoiar a divulgação de produtos, serviços, lojas e eventos da comunidade de **Enseada dos Corais**, **Gaibu** e região.
>
> **Projeto Integrador III — Sistemas para Internet — Universidade Católica de Pernambuco (UNICAP) — Equipe 04.**

---

## Sumário

1. [Sobre o projeto](#sobre-o-projeto)
2. [Links](#links)
3. [Funcionalidades](#funcionalidades)
4. [Arquitetura e tecnologias](#arquitetura-e-tecnologias)
5. [Estrutura do repositório](#estrutura-do-repositório)
6. [Como executar localmente](#como-executar-localmente)
7. [Rotas do front-end](#rotas-do-front-end)
8. [Endpoints da API](#endpoints-da-api)
9. [Chatbot e WhatsApp](#chatbot-e-whatsapp)
10. [Regras de negócio](#regras-de-negócio)
11. [Testes automatizados](#testes-automatizados)
12. [Deploy](#deploy)
13. [Variáveis de ambiente](#variáveis-de-ambiente)
14. [Status do desenvolvimento](#status-do-desenvolvimento)
15. [Documentação complementar](#documentação-complementar)
16. [Equipe 04](#equipe-04)

---

## Sobre o projeto

O ISAC Marketplace é uma plataforma digital comunitária que aproxima moradores, consumidores e comerciantes locais. Ela reúne **anúncios de produtos e serviços**, **informações institucionais** e **eventos da comunidade** em um único ambiente, com três perfis de uso: **visitante**, **loja** e **administrador**.

Além do site, o projeto tem um **chatbot conversacional** e uma integração com o **WhatsApp** (via Evolution API), para que a pessoa possa buscar produtos e anunciar sem precisar abrir o site.

### Objetivos

- Fortalecer a divulgação do comércio e dos serviços locais.
- Facilitar a busca por produtos, lojas e eventos da região.
- Dar aos lojistas ferramentas para cadastrar e gerenciar seus anúncios.
- Centralizar as informações institucionais do ISAC.
- Ampliar os canais de comunicação com recursos conversacionais e WhatsApp.

---

## Links

| O quê | Link |
|---|---|
| Site (front-end, Vercel) | https://isac-marketplace-time-4.vercel.app |
| Repositório | https://github.com/SIN-disciplina-PI3/isac-marketplace-time-4 |
| API (back-end, Render) | https://isac-marketplace-api.onrender.com · local: `http://localhost:8080` |
| Progresso por fase | [`docs/PROGRESSO.md`](docs/PROGRESSO.md) |
| Decisões técnicas | [`docs/DECISOES.md`](docs/DECISOES.md) |
| Fluxo do chatbot (Typebot) | [`docs/typebot-fluxo.md`](docs/typebot-fluxo.md) |

> **Sobre o site online:** o site no Vercel usa a API hospedada no Render. No plano gratuito, a API "dorme" após 15 minutos sem uso. O primeiro acesso depois disso pode levar cerca de 1 minuto. **Antes de apresentar, abra o link da API uma vez** (por exemplo `/api/categorias`) para acordá-la.

---

## Funcionalidades

### Área pública
- Página inicial com busca, destaques e eventos.
- Vitrine com filtros por termo, categoria e bairro (com paginação).
- Detalhes do anúncio, com botões de compartilhar/copiar link e a seção **"Você também pode gostar"**.
- Eventos da comunidade e páginas institucionais do ISAC.
- Página "Como anunciar" com os planos.
- Botões que abrem o **WhatsApp** do vendedor com mensagem pronta (links `wa.me` dinâmicos).

### Área da loja
- Cadastro de loja e login.
- Consulta e atualização dos dados da loja.
- Criação, edição e gerenciamento de anúncios (inclui envio de foto).
- Alterar disponibilidade, **pausar**, **reativar** e **renovar** anúncios.
- Consulta da assinatura (plano, vigência e uso da cota).

### Painel administrativo
- Gerenciamento de lojas e assinaturas (confirmar pagamento, cancelar, inativar vencidas).
- **Moderação de anúncios** (aprovar ou rejeitar com motivo).
- CRUD de categorias, eventos e conteúdos institucionais.
- Métricas: anúncios ativos, lojas por status, total de buscas, termos mais buscados e buscas sem resultado.

### Chatbot e WhatsApp
- Simulador do chatbot via API (não exige WhatsApp).
- Máquina de estados com comandos conversacionais.
- Webhook para receber mensagens da Evolution API.
- Rotinas agendadas: expiração de anúncios, aviso de pré-expiração por WhatsApp e inativação de assinaturas vencidas.

---

## Arquitetura e tecnologias

```
 Navegador ──► Front-end React (Vercel) ──► API Spring Boot (Render) ──► Banco
                                                  ▲                    (H2 em dev /
 WhatsApp ──► Evolution API ───(webhook)──────────┘                     PostgreSQL no Render em prod)
```

O back-end é organizado em camadas: **Controller → Service → Repository → Banco**, com **Model** (entidades), **DTO** (dados de entrada e saída) e pacotes específicos de `security`, `storage`, `whatsapp`, `scheduler` e `exception`.

| Camada | Tecnologias |
|---|---|
| **Front-end** | React 18, Vite 5, TypeScript, Tailwind CSS, React Router v6 |
| **Back-end** | Java 17, Spring Boot 3.2.5, Spring Data JPA, Spring Security, JWT, Flyway |
| **Banco de dados** | Dev/testes: H2 em memória (`MODE=PostgreSQL`) · Produção: PostgreSQL permanente (Render PostgreSQL / Supabase) |
| **Mensageria** | Evolution API v2 (`EvolutionApiGateway`) e `LogWhatsAppGateway` (só registra no log, para dev/testes) |
| **Fotos** | `ArmazenamentoFotos` com duas implementações: local e Supabase Storage |
| **Testes** | Back-end: JUnit 5, Mockito, MockMvc, Spring Boot Test, JaCoCo · Front-end: Vitest + Testing Library |
| **Deploy** | Vercel (front-end), Render com Docker (back-end) |

### Decisões de projeto que valem destacar
- **Strategy:** `ArmazenamentoFotos` define a abstração e `ArmazenamentoLocalFotos` / `ArmazenamentoSupabaseFotos` são as estratégias; a propriedade `storage.tipo` (`STORAGE_TYPE`) escolhe qual usar.
- **Inversão de dependência:** serviços dependem de interfaces de repositório e do `WhatsAppGateway`, o que permite trocar a implementação e testar com mocks.
- **Autenticação stateless:** JWT assinado com HMAC-SHA256, com `JwtAuthenticationFilter` e papéis `ROLE_ADMIN` e `ROLE_LOJA`.
- **Banco versionado:** migrações Flyway (`V1__criacao_tabelas`, `V2__indices`, `V3__importador_whatsapp`).

---

## Estrutura do repositório

```
isac-marketplace-time-4/
├── backend/             → API Spring Boot (Java)
│   ├── src/main/java/com/isac/marketplace/
│   │   ├── controller/  → endpoints REST
│   │   ├── service/     → regras de negócio
│   │   ├── repository/  → persistência (Spring Data JPA)
│   │   ├── model/       → entidades e enums
│   │   ├── dto/         → objetos de entrada e saída
│   │   ├── security/    → JWT e Spring Security
│   │   ├── storage/     → armazenamento de fotos (local / Supabase)
│   │   ├── whatsapp/    → gateways (Evolution API / log)
│   │   ├── scheduler/   → rotinas agendadas
│   │   └── exception/   → tratamento de erros
│   ├── src/main/resources/ → application*.yml, migrações Flyway, dados-demo.sql
│   ├── src/test/java/   → testes automatizados
│   └── Dockerfile
├── frontend/            → site React (TypeScript)
│   ├── src/pages/       → telas públicas, /loja e /admin
│   ├── src/components/  → componentes reutilizáveis
│   └── vercel.json
├── docs/                → PROGRESSO.md, DECISOES.md, typebot-fluxo.md
├── render.yaml          → configuração do deploy do back-end
└── mvn.cmd              → atalho do Maven (também há um em backend/)
```

---

## Como executar localmente

Você vai precisar de **dois terminais**: um para o back-end e outro para o front-end.

### Pré-requisitos
- **JDK 17** (confira com `java -version`)
- **Node.js 18 ou mais novo** (confira com `node -v`)
- **Maven 3.9+** ou o atalho `.\mvn.cmd` já incluído no repositório
- **Git**

### 1) Back-end (terminal 1)
```powershell
cd backend
.\mvn.cmd spring-boot:run
```
A API sobe em `http://localhost:8080` com o perfil `dev`: banco H2 em memória e dados de demonstração carregados automaticamente (`dados-demo.sql`).

**Usuários de demonstração**

| Perfil | E-mail | Senha |
|---|---|---|
| Administrador | `admin@isac.org.br` | `admin123` |
| Loja (Tapiocaria) | `tapiocaria@isac-demo.local` | `loja123` |

> Credenciais apenas para o ambiente local/demonstração. Nunca use em produção.

### 2) Front-end (terminal 2)
```powershell
cd frontend
npm install
npm run dev
```
O site abre em `http://localhost:3000`. As chamadas para `/api` são repassadas automaticamente ao back-end em `localhost:8080` (configurado em `vite.config.ts`).

---

## Rotas do front-end

**Públicas**

| Rota | Tela |
|---|---|
| `/` | Página inicial (busca, destaques, eventos) |
| `/vitrine` | Vitrine com busca por termo, categoria e bairro |
| `/anuncios/:id` | Detalhes de um anúncio |
| `/eventos` | Eventos da comunidade |
| `/sobre` e `/institucional/sobre` | Sobre o ISAC |
| `/institucional/:chave` | Conteúdos institucionais (ex.: `agricultura`, `como-anunciar`) |
| `/como-anunciar` | Como anunciar e planos |
| `/login` | Login |
| `/cadastro-loja` | Cadastro de loja |
| qualquer outra | Página "não encontrada" |

**Área da loja** (login `LOJA` ou `ADMIN`): `/loja`, `/loja/anuncios`, `/loja/dados`

**Painel admin** (login `ADMIN`): `/admin`, `/admin/lojas`, `/admin/anuncios`, `/admin/categorias`, `/admin/eventos`, `/admin/conteudos`

> Quem não estiver logado é redirecionado para `/login` ao tentar abrir rotas da loja ou do admin.

---

## Endpoints da API

### Públicos

| Método | Endpoint | Descrição |
|---|---|---|
| `GET` | `/api/busca?termo=&categoria=&bairro=&pagina=` | Busca na vitrine com filtros |
| `GET` | `/api/anuncios/{id}` | Detalhes do anúncio |
| `GET` | `/api/categorias` | Categorias ativas |
| `GET` | `/api/eventos` | Eventos comunitários |
| `GET` | `/api/conteudos/{chave}` | Textos institucionais (ex.: `/api/conteudos/sobre`) |
| `POST` | `/api/lojas` | Cadastro de loja |
| `POST` | `/api/auth/login` | Login (retorna token JWT) |
| `POST` | `/api/chatbot/mensagens` | Simulador do chatbot |
| `POST` | `/api/webhook/whatsapp` | Webhook da Evolution API |

### Loja autenticada
Enviar o cabeçalho `Authorization: Bearer <token>`.

| Método | Endpoint | Descrição |
|---|---|---|
| `GET` / `PUT` | `/api/minha-loja` | Consultar e atualizar dados da loja |
| `GET` / `POST` | `/api/minha-loja/anuncios` | Listar e criar anúncios |
| `GET` | `/api/minha-loja/assinatura` | Plano, vigência e cota |
| `PUT` | `/api/anuncios/{id}` | Editar anúncio (somente o dono) |
| `POST` | `/api/anuncios/{id}/foto` | Enviar foto do anúncio |
| `PATCH` | `/api/anuncios/{id}/disponibilidade` | Alterar disponibilidade |
| `POST` | `/api/anuncios/{id}/renovar` | Renovar prazo |
| `POST` | `/api/anuncios/{id}/pausar` | Pausar |
| `POST` | `/api/anuncios/{id}/reativar` | Reativar |

### Administrador
Tudo sob `/api/admin/**` (papel `ADMIN`):

| Recurso | Endpoints |
|---|---|
| Lojas e assinaturas | `GET /api/admin/lojas?status=`, `GET /api/admin/lojas/{id}`, `POST .../lojas/{id}/assinatura/pagamento`, `POST .../lojas/{id}/assinatura/cancelamento`, `POST /api/admin/assinaturas/vencidas/inativacao` |
| Moderação | `GET /api/admin/anuncios?status=`, `POST .../anuncios/{id}/aprovar`, `POST .../anuncios/{id}/rejeitar` |
| Cadastros | CRUD em `/api/admin/categorias`, `/api/admin/eventos` e `/api/admin/conteudos` |
| Métricas | `GET /api/admin/metricas` |

Detalhes adicionais em [`docs/PROGRESSO.md`](docs/PROGRESSO.md).

---

## Chatbot e WhatsApp

### Fluxo
1. A pessoa envia uma mensagem pelo WhatsApp.
2. A **Evolution API** recebe e encaminha o evento `MESSAGES_UPSERT` ao webhook do back-end.
3. O back-end valida o segredo do webhook e processa a mensagem no `ChatbotService` / `ConversaService`.
4. O gateway configurado envia a resposta (Evolution API) ou apenas a registra no log (`LogWhatsAppGateway`).

### Comandos conversacionais
`/anunciar`, `/buscar`, `/meusanuncios`, `/renovar`, `/pausar`, `/reativar`, `/cancelar`, além de `/menu` (ou `/inicio`) e `/ajuda`. O desenho completo da conversa está em [`docs/typebot-fluxo.md`](docs/typebot-fluxo.md).

### Testando sem WhatsApp
Com o back-end rodando:
```powershell
curl -X POST http://localhost:8080/api/chatbot/mensagens `
  -H "Content-Type: application/json" `
  -d '{"telefone": "81999990001", "texto": "tapioca"}'
```
A resposta traz os anúncios encontrados e o link `wa.me` para falar com o vendedor.

### Ligando o robô de verdade
1. Ter uma instância da **Evolution API** conectada ao número do ISAC.
2. Iniciar o back-end com `WHATSAPP_EVOLUTION_ENABLED=true`, `EVOLUTION_BASE_URL`, `EVOLUTION_API_KEY`, `EVOLUTION_INSTANCE` e `WHATSAPP_WEBHOOK_SECRET` (veja a [tabela de variáveis](#variáveis-de-ambiente)).
3. Na Evolution API, cadastrar o webhook `https://<endereço-da-api>/api/webhook/whatsapp` com o evento `MESSAGES_UPSERT`. O segredo vai no cabeçalho `apikey` ou `x-webhook-secret`.

> O back-end precisa estar em endereço público (hospedado ou via túnel, como ngrok) para a Evolution API conseguir chamar o webhook.
> A integração com a Evolution API está **em andamento** (ver [Status](#status-do-desenvolvimento)).

---

## Regras de negócio

- **Plano gratuito:** a loja pode ter até **2 anúncios ativos** (`LIMITE_GRATUITO`); ao tentar passar disso, a API recusa com o erro `COTA_EXCEDIDA`. Lojas **assinantes** ativas anunciam sem esse limite e seus anúncios ganham destaque.
- **Validações:** título obrigatório e preço válido na criação e edição de anúncios.
- **Moderação:** quando a moderação está ligada (propriedade `moderacao.obrigatoria`, desligada por padrão no código), o anúncio novo fica `PENDENTE_MODERACAO` até o administrador aprovar (`ATIVO`) ou rejeitar (`REJEITADO`, com motivo). Com ela desligada, o anúncio já nasce `ATIVO`.
- **Prazo e renovação:** o anúncio vale **15 dias** (configurável em `anuncio.dias-expiracao`) e a renovação reinicia esse prazo; anúncio rejeitado não pode ser renovado.
- **Titularidade:** o serviço confere se o anúncio pertence à loja do usuário logado antes de editar, alterar disponibilidade, pausar, reativar ou renovar.
- **Visibilidade na busca:** o anúncio só aparece se estiver ativo, disponível, dentro do prazo e com a loja elegível.
- **Rotinas agendadas:** marcam anúncios vencidos como `EXPIRADO`, enviam aviso por WhatsApp antes da expiração (com o comando `/renovar`) e inativam assinaturas vencidas.

---

## Testes automatizados

### Back-end
```powershell
cd backend
.\mvn.cmd test
```
O relatório de cobertura **JaCoCo** fica em `backend/target/site/jacoco/index.html`.

Os testes unitários usam **Mockito**: repositórios e serviços são substituídos por *mocks* (objetos falsos) e as respostas são definidas com *stubs* (`when(...).thenReturn(...)`), permitindo testar cada parte sem banco de dados. Todos os controllers e serviços com regra de negócio têm teste próprio em `backend/src/test/java`, e há também testes de segurança (401/403 e JWT), agendadores, armazenamento de fotos, gateways do WhatsApp e um teste de integração (`MarketplaceIntegrationTest`).

### Front-end
```powershell
cd frontend
npm run test
```

| Arquivo | O que testa |
|---|---|
| `CardAnuncio.test.tsx` | Card de anúncio (preço, selo, link) |
| `AnunciosRelacionados.test.tsx` | Seção "Você também pode gostar" com anúncios relacionados |
| `Vitrine.test.tsx` | Busca e listagem da vitrine |
| `Login.test.tsx` | Formulário de login e mensagens de erro |
| `ProtectedRoute.test.tsx` | Bloqueio de páginas por papel (`LOJA`/`ADMIN`) |
| `Rotas.test.tsx` | Abre **todas as rotas** do site com a API fora do ar (fetch simulado com *stub*), confere que nenhuma tela quebra, que rotas protegidas vão para o login e que endereços inexistentes mostram "Página não encontrada" |

> A quantidade de testes registrada em [`docs/PROGRESSO.md`](docs/PROGRESSO.md) pode estar desatualizada. Rode os comandos acima para obter os números atuais.

---

## Deploy

### Front-end — Vercel
- **Root Directory:** `frontend`
- **Build Command:** `npm run build` · **Output Directory:** `dist`
- `frontend/vercel.json` faz todas as rotas abrirem o `index.html`; sem ele, atualizar a página ou abrir um link direto (ex.: `/vitrine`) dá erro 404.
- Criar no Vercel a variável `VITE_API_BASE_URL` com o endereço da API (sem `/` no final) e fazer **Redeploy**.

### Back-end e Banco Permanente — Render (plano gratuito)
O repositório já traz `backend/Dockerfile` e `render.yaml` configurados com `SPRING_PROFILES_ACTIVE=prod`, health check em `/api/categorias` e suporte direto à variável `DATABASE_URL` do PostgreSQL do Render.

1. No Render (https://render.com), criar o banco: **New +** → **PostgreSQL** (`Name: isac-marketplace-db`, versão `16+`, plano **Free**) → **Create Database**.
2. Na página do banco criado (**Connections**), copiar a **Internal Database URL** (se o banco e a API estiverem na mesma conta/região) ou a **External Database URL** (se estiverem em contas diferentes — o `ProdDataSourceConfig` já aplica `?sslmode=require` automaticamente).
3. No serviço **`isac-marketplace-api` → Environment**, definir `SPRING_PROFILES_ACTIVE=prod` e `DATABASE_URL=<URL copiada>` (nunca salvar a URL com senha no Git) e salvar para reiniciar o deploy.
4. No Vercel, em **Settings → Environment Variables**, manter `VITE_API_BASE_URL` apontando para o endereço público da API (sem `/` no final).

**Bom saber**
- Com o perfil `prod` e o PostgreSQL do Render, **os dados permanecem salvos de forma permanente e não resetam quando o servidor reinicia ou hiberna**.
- Na **primeira inicialização** com o banco vazio, o `DataLoader` aplica os dados iniciais (`dados-demo.sql` + usuários iniciais). Nas reinicializações seguintes, a carga inicial é ignorada automaticamente para preservar todos os cadastros reais.
- Em produção, **defina sempre** `JWT_SECRET` e `WHATSAPP_WEBHOOK_SECRET` próprios (o `render.yaml` já gera valores automaticamente).

---

## Variáveis de ambiente

| Variável | Para que serve |
|---|---|
| `PORT` | Porta do servidor |
| `SPRING_PROFILES_ACTIVE` | Perfil: `dev` (H2 + demo) ou `prod` (PostgreSQL permanente) |
| `DATABASE_URL` | URL nativa `postgresql://...` do Render PostgreSQL em `prod` (convertida automaticamente para JDBC + SSL) |
| `SPRING_DATASOURCE_URL` / `_USERNAME` / `_PASSWORD` | Alternativa JDBC padrão (`jdbc:postgresql://...`) para PostgreSQL / Supabase em `prod` |
| `JWT_SECRET` | Chave de assinatura dos tokens JWT |
| `WHATSAPP_EVOLUTION_ENABLED` | `true` liga o envio real de mensagens (sem isso, só log) |
| `EVOLUTION_BASE_URL` | Endereço da Evolution API |
| `EVOLUTION_API_KEY` | Chave da Evolution API |
| `EVOLUTION_INSTANCE` | Nome da instância (padrão `isac`) |
| `WHATSAPP_WEBHOOK_SECRET` | Segredo enviado pela Evolution no cabeçalho `apikey` ou `x-webhook-secret` |
| `STORAGE_TYPE` | `local` (padrão) ou `supabase` |
| `STORAGE_LOCAL_DIR` | Pasta das fotos no modo local |
| `SUPABASE_URL` / `SUPABASE_KEY` | Acesso ao Supabase Storage |
| `VITE_API_BASE_URL` | (Front-end) endereço público da API |

---

## Status do desenvolvimento

| Fase | Descrição | Status |
|---|---|---|
| 1 | Núcleo do back-end (domínio, Flyway, H2, serviços, chatbot básico) | Concluída |
| 2 | WhatsApp conversacional e armazenamento de fotos | Concluída |
| 3 | Segurança (JWT), área da loja e painel admin | Concluída |
| 4 | Front-end React (vitrine, gestão, testes) | Concluída |
| 5 | Importador de WhatsApp (parser de chat `.txt`) e métricas | Próxima |
| 6 | Docker Compose, CI (GitHub Actions) e documentação final | Não iniciada |
| — | Conexão do número real e webhook com a Evolution API | Em andamento |

---

## Documentação complementar

| Arquivo | Conteúdo |
|---|---|
| [`docs/PROGRESSO.md`](docs/PROGRESSO.md) | Registro das fases, entregas e endpoints |
| [`docs/DECISOES.md`](docs/DECISOES.md) | Decisões técnicas e justificativas |
| [`docs/typebot-fluxo.md`](docs/typebot-fluxo.md) | Fluxo conversacional do chatbot |

---

## Equipe 04

**Projeto Integrador III — Sistemas para Internet — UNICAP**

| Contribuição | Responsável(is) |
|---|---|
| Núcleo do projeto, refatoração do front-end (Vitrine, Eventos, Sobre, fallbacks visuais) e correções SQL/UTF-8 (`dados-demo.sql`, `DataLoader`) | João Pedro Couto |
| Chatbot no WhatsApp (menu conversacional, links dinâmicos `wa.me` no front-end e `ChatbotService`) + ajuste no `MarketplaceIntegrationTest` | João Pedro Couto |
| Testes unitários (mocks e stubs) | Isabella Martins |
| Hospedagem do back-end (Render) e deploy do front-end (Vercel) | Isabella Martins |
| Revisão das rotas e documentação | Raisa Alves e Isabella Martins |
| Tela do anúncio: seção "Você também pode gostar", botões de compartilhar e copiar link, e testes do componente `AnunciosRelacionados` | Raisa Alves |
| Conteúdo real do ISAC com base no site oficial (nome oficial, página Sobre, pilares, eventos, contatos e mensagem do robô) | Raisa Alves |
| Integração do WhatsApp com a Evolution API (conexão do número e webhook) — em andamento | Ákila Ariel |
| Documentação acadêmica do projeto: análise da arquitetura em camadas, relação com princípios SOLID e GRASP, identificação do padrão Strategy (com Factory e Facade como propostas de melhoria) e registro de propostas de melhoria | Julia Rodrigues |
| _a definir pela equipe_ | Lucca Matheus |
| Banco de dados permanente em produção (PostgreSQL no Render, perfil `prod`, `ProdDataSourceConfig`, carga inicial segura e compatibilidade SQL) + testes unitários | Nathan Lima |

---

*Projeto acadêmico desenvolvido pela Equipe 04 para o Projeto Integrador III do curso de Sistemas para Internet da Universidade Católica de Pernambuco (UNICAP).*
