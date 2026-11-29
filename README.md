# ISAC Marketplace

> Marketplace Comunitário e Conversacional do **ISAC** (Instituto Social e Ambiental do Cabo, em Cabo de Santo Agostinho - PE).
> Desenvolvido com foco na comunidade de **Enseada dos Corais**, Gaibu e região.
> Projeto Integrador III — Sistemas para Internet (Unicap) — **Equipe 04**.

---

## 🔗 Links do Projeto

| O quê | Link |
|---|---|
| Site (front-end no Vercel) | https://isac-marketplace-time-4.vercel.app |
| Repositório | https://github.com/SIN-disciplina-PI3/isac-marketplace-time-4 |
| API (back-end) | Local: `http://localhost:8080` · Online: https://isac-marketplace-api.onrender.com |
| Progresso por fase | [`docs/PROGRESSO.md`](docs/PROGRESSO.md) |
| Decisões técnicas | [`docs/DECISOES.md`](docs/DECISOES.md) |
| Fluxo do chatbot (Typebot) | [`docs/typebot-fluxo.md`](docs/typebot-fluxo.md) |

> **Sobre o site online:** o site no Vercel usa a API hospedada no Render. No plano gratuito, a API "dorme" após 15 minutos sem uso, e o primeiro acesso depois disso pode levar cerca de 1 minuto.

---

## 📌 Visão Geral da Arquitetura

```
 Navegador ──► Front-end React (Vercel) ──► API Spring Boot ──► Banco (H2 em dev / PostgreSQL-Supabase em prod)
                                              ▲
 WhatsApp ──► Evolution API ──(webhook)───────┘
```

- **Front-end:** React 18 + Vite 5 + TypeScript + Tailwind CSS + React Router v6
- **Back-end:** Java 17 + Spring Boot 3.2.5 + Spring Data JPA + Spring Security (JWT) + Flyway
- **Banco de dados:**
  - Desenvolvimento e testes: **H2 em memória** (`MODE=PostgreSQL`)
  - Produção: **PostgreSQL** (Supabase)
- **Mensageria:** WhatsApp Gateway com **Evolution API (v2)** e **LogWhatsAppGateway** (apenas registra no log, usado em dev/testes)
- **Testes:** JUnit 5, Mockito, MockMvc e Spring Boot Test (back-end, com cobertura **JaCoCo**); Vitest + Testing Library (front-end)

### Estrutura de pastas

```
isac-marketplace-time-4/
├── backend/    → API Spring Boot (Java)
├── frontend/   → Site React (TypeScript)
└── docs/       → Documentação (progresso, decisões, fluxo do chatbot)
```

---

## 🚀 Como Rodar o Projeto no Computador

Você vai precisar de **dois terminais abertos**: um para o back-end e outro para o front-end.

### Pré-requisitos
- **JDK 17** (confira com `java -version`)
- **Node.js 18 ou mais novo** (confira com `node -v`)
- Maven 3.9+ **ou** o atalho `.\mvn.cmd` que já vem no repositório

### 1) Back-end (terminal 1)
```powershell
cd backend
.\mvn.cmd spring-boot:run
```
A API sobe em `http://localhost:8080` com o perfil `dev`: banco H2 em memória e dados de demonstração carregados automaticamente (`dados-demo.sql`).

**Usuários de demonstração:**

| Papel | E-mail | Senha |
|---|---|---|
| Administrador | `admin@isac.org.br` | `admin123` |
| Loja (Tapiocaria) | `tapiocaria@isac-demo.local` | `loja123` |

### 2) Front-end (terminal 2)
```powershell
cd frontend
npm install
npm run dev
```
O site abre em `http://localhost:3000`. As chamadas para `/api` são repassadas automaticamente para o back-end em `localhost:8080` (configurado em `vite.config.ts`).

---

## 🧪 Testes Automatizados

### Back-end
```powershell
cd backend
.\mvn.cmd test
```
Gera o relatório de cobertura JaCoCo em `backend/target/site/jacoco/index.html`.

Os testes unitários usam **Mockito**: os repositórios e serviços são substituídos por **mocks** (objetos falsos) e as respostas são definidas com **stubs** (`when(...).thenReturn(...)`), para testar cada parte sem precisar de banco de dados. Todos os controllers e serviços com regra de negócio têm teste próprio em `backend/src/test/java`.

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
| `ProtectedRoute.test.tsx` | Bloqueio de páginas por papel (LOJA/ADMIN) |
| `Rotas.test.tsx` | Abre **todas as rotas** do site com a API fora do ar (fetch simulado com *stub*) e confere que nenhuma tela quebra, que as rotas protegidas mandam para o login e que endereços inexistentes mostram "Página não encontrada" |

---

## 🗺️ Rotas do Site (Front-end)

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

**Área da loja** (login LOJA ou ADMIN): `/loja`, `/loja/anuncios`, `/loja/dados`

**Painel admin** (login ADMIN): `/admin`, `/admin/lojas`, `/admin/anuncios`, `/admin/categorias`, `/admin/eventos`, `/admin/conteudos`

> Se a pessoa não estiver logada, as rotas da loja e do admin redirecionam para `/login`.

---

## 📑 Principais Endpoints da API

**Públicos**
- `GET /api/busca?termo=&categoria=&bairro=&pagina=` — Busca na vitrine com filtros
- `GET /api/anuncios/{id}` — Detalhes do anúncio
- `GET /api/categorias` — Categorias ativas
- `GET /api/eventos` — Eventos comunitários
- `GET /api/conteudos/{chave}` — Textos institucionais (ex.: `/api/conteudos/sobre`)
- `POST /api/lojas` — Cadastro de loja
- `POST /api/auth/login` — Login (retorna token JWT)
- `POST /api/chatbot/mensagens` — Simulador do chatbot
- `POST /api/webhook/whatsapp` — Webhook que recebe mensagens da Evolution API

**Loja autenticada** (`Authorization: Bearer <token>`)
- `GET|PUT /api/minha-loja`, `GET|POST /api/minha-loja/anuncios`, `GET /api/minha-loja/assinatura`
- `PUT /api/anuncios/{id}`, `PATCH /api/anuncios/{id}/disponibilidade`, `POST /api/anuncios/{id}/renovar|pausar|reativar`

**Administrador** — tudo em `/api/admin/**` (lojas, assinaturas, moderação de anúncios, categorias, eventos, conteúdos e métricas). Lista completa em [`docs/PROGRESSO.md`](docs/PROGRESSO.md).

### Testando o chatbot sem WhatsApp
Com o back-end rodando:
```powershell
curl -X POST http://localhost:8080/api/chatbot/mensagens `
  -H "Content-Type: application/json" `
  -d '{"telefone": "81999990001", "texto": "tapioca"}'
```
A resposta traz os anúncios encontrados e o link `wa.me` para falar com o vendedor.

---

## 💬 Chatbot no WhatsApp (Evolution API)

O site tem botões que abrem o WhatsApp com mensagem pronta. Para o **robô responder automaticamente**, é preciso:

1. Ter uma instância da **Evolution API** conectada ao número do ISAC.
2. Iniciar o back-end com estas variáveis de ambiente:

| Variável | Para que serve |
|---|---|
| `WHATSAPP_EVOLUTION_ENABLED=true` | Liga o envio real de mensagens (sem isso, as respostas só aparecem no log) |
| `EVOLUTION_BASE_URL` | Endereço da Evolution API |
| `EVOLUTION_API_KEY` | Chave da Evolution API |
| `EVOLUTION_INSTANCE` | Nome da instância (padrão `isac`) |
| `WHATSAPP_WEBHOOK_SECRET` | Segredo que a Evolution envia no cabeçalho `apikey` ou `x-webhook-secret` |

3. Na Evolution API, cadastrar o webhook apontando para `https://<endereço-da-api>/api/webhook/whatsapp`, com o evento `MESSAGES_UPSERT`.

> O back-end precisa estar em um endereço público (hospedado ou via túnel como ngrok) para a Evolution API conseguir chamar o webhook.

---

## ☁️ Publicação (Deploy)

### Front-end — Vercel
- **Root Directory:** `frontend`
- **Build Command:** `npm run build` · **Output Directory:** `dist`
- O arquivo `frontend/vercel.json` faz todas as rotas abrirem o `index.html`. Sem ele, ao **atualizar a página** ou abrir um link direto (ex.: `/vitrine`), o Vercel mostrava erro 404.
- Quando a API estiver hospedada, criar no Vercel a variável `VITE_API_BASE_URL` com o endereço dela (ex.: `https://isac-api.onrender.com`) e fazer um novo deploy.

### Back-end — Render (plano gratuito)
O repositório já tem tudo pronto: `backend/Dockerfile` (como montar a aplicação) e `render.yaml` (configuração do serviço).

1. Criar uma conta em https://render.com entrando com o GitHub.
2. Clicar em **New +** → **Blueprint** e escolher este repositório.
3. Confirmar em **Apply**. O primeiro deploy leva de 5 a 10 minutos.
4. Quando terminar, copiar o endereço gerado (ex.: `https://isac-marketplace-api.onrender.com`) e testar abrindo `<endereço>/api/categorias` no navegador. Se aparecer uma lista em JSON, a API está no ar.
5. No Vercel, em **Settings → Environment Variables**, criar `VITE_API_BASE_URL` com esse endereço (sem `/` no final) e fazer **Redeploy**.

**Bom saber:**
- No plano gratuito, a API "dorme" depois de 15 minutos sem uso. O primeiro acesso depois disso demora cerca de 1 minuto. **Antes de apresentar, abra o link da API uma vez para acordá-la.**
- Está configurada com o perfil `dev` (banco H2 + dados de demonstração). Os dados voltam ao inicial sempre que o servidor reinicia. Para guardar dados de verdade, trocar `SPRING_PROFILES_ACTIVE` para `prod` e preencher `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME` e `SPRING_DATASOURCE_PASSWORD` com os dados do Supabase.
- Variáveis aceitas pelo back-end: `PORT`, `SPRING_PROFILES_ACTIVE`, `JWT_SECRET`, `WHATSAPP_WEBHOOK_SECRET`, `WHATSAPP_EVOLUTION_ENABLED`, `EVOLUTION_BASE_URL`, `EVOLUTION_API_KEY`, `EVOLUTION_INSTANCE`, `STORAGE_TYPE`, `SUPABASE_URL`, `SUPABASE_KEY`.

---

## 👥 Equipe 04

| Tarefa | Responsáveis |
|---|---|
| Núcleo do projeto, refatoração do front-end (Vitrine, Eventos, Sobre, fallbacks visuais) e correções SQL/UTF-8 (`dados-demo.sql`, `DataLoader`) | João Pedro Couto |
| Chatbot no WhatsApp (menu conversacional, links dinâmicos `wa.me` no front-end e `ChatbotService`) + ajuste no `MarketplaceIntegrationTest` | João Pedro Couto |
| Testes unitários (mocks e stubs) | Isabella Martins |
| Hospedagem do back-end (Render) e deploy do front-end (Vercel) | Isabella Martins |
| Revisão das rotas e documentação | Raisa Alves e Isabella Martins |
| Tela do anúncio: seção "Você também pode gostar", botões de compartilhar e copiar link, e testes do componente `AnunciosRelacionados` | Raisa Alves |
| Conteúdo real do ISAC com base no site oficial (nome oficial, página Sobre, pilares, eventos, contatos e mensagem do robô) | Raisa Alves |
| Integração do WhatsApp com a Evolution API (conexão do número e webhook) — em andamento | Ákila Ariel |
| _a definir_ | Julia Rodrigues |
| _a definir_ | Lucca Matheus |
| _a definir_ | Nathan Lima |
