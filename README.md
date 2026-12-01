# 💰 FinUp

Sistema completo de controle financeiro pessoal desenvolvido como projeto acadêmico no IFSC. Uma plataforma moderna que combina gestão de finanças, integração bancária via Open Finance, análise inteligente com IA e automação via Telegram.

## 🎯 O que é o FinUp?

O FinUp é mais que um simples gerenciador financeiro. Ele oferece:

- 💳 **Controle total** de receitas e despesas com categorização automática
- 🏦 **Integração bancária** via Open Finance (Pluggy) para importação automática de transações
- 🤖 **Análise inteligente** com OpenAI para insights sobre seus gastos e sugestões personalizadas
- 📱 **Bot do Telegram** para consultar saldos, adicionar transações e receber alertas em tempo real
- 📊 **Dashboard interativo** com visualizações gráficas dos seus gastos por categoria e período
- 📄 **OCR de comprovantes** para extrair dados de notas fiscais e recibos automaticamente
- 🏢 **Consulta empresarial** integrada com CNPJá para validar fornecedores e prestadores
- 📈 **Relatórios personalizados** exportáveis em diversos formatos

## 🏗️ Arquitetura

O projeto é composto por três aplicações independentes:

| Módulo | Tecnologia | Porta padrão |
|---|---|---|
| `back-finup` | Spring Boot 4 · Java 21 · MySQL | 8080 |
| `cnae-api` | Spring Boot 4 · Java 21 · MySQL | 8081 |
| `front-finup` | Angular 21 · Tailwind CSS | 4200 |

**`back-finup`** é a API principal que gerencia usuários, transações, categorias, integração com serviços externos (Pluggy, OpenAI, Telegram) e toda a lógica de negócio.

**`cnae-api`** é um microsserviço auxiliar responsável por classificar CNAEs (Classificação Nacional de Atividades Econômicas) em classe principal e subclasse, usado para categorizar automaticamente empresas.

**`front-finup`** é a interface web moderna e responsiva construída com Angular e Tailwind CSS.

## 📋 Pré-requisitos

Antes de começar, certifique-se de ter instalado:

- ☕ **Java 21+** ([Download](https://adoptium.net/))
- 📦 **Maven 3.9+** (ou use os wrappers `mvnw` incluídos no projeto)
- 🟢 **Node.js 20+** e **npm 10+** ([Download](https://nodejs.org/))
- 🐬 **MySQL 8+** ([Download](https://dev.mysql.com/downloads/))
- 🗄️ Dois bancos de dados MySQL criados (veja instruções abaixo)

## ⚙️ Configuração

### 🔧 back-finup

Crie o arquivo `back-finup/.env` com as seguintes variáveis:

```properties
# Banco de dados
DB_URL=jdbc:mysql://localhost:3306/finup
DB_USERNAME=seu_usuario
DB_PASSWORD=sua_senha

# Segurança JWT
JWT_SECRET=sua_chave_secreta_jwt

# Bot do Telegram (obtenha em https://t.me/BotFather)
TELEGRAM_BOT_TOKEN=seu_token_do_bot

# OpenAI (obtenha em https://platform.openai.com/api-keys)
OPENAI_KEY=sk-...

# Pluggy — Open Finance (obtenha em https://dashboard.pluggy.ai)
CLIENT_ID_PLUGGY=seu_client_id
CLIENT_SECRET_PLUGGY=seu_client_secret

# CNPJá — opcional, sem chave funciona com limite de 5 req/min por IP
# Obtenha em: https://cnpja.com/me/api-key
CNPJA_API_KEY=

# URL da cnae-api — padrão: http://localhost:8081
CNAE_API_URL=http://localhost:8081
```

### cnae-api

Crie o arquivo `cnae-api/.env` com as variáveis abaixo:

```properties
# Porta em que a API vai subir
PORT=8081

# Banco de dados (pode ser o mesmo servidor, banco diferente)
CNAE_DB_URL=jdbc:mysql://localhost:3306/cnae
CNAE_DB_USERNAME=seu_usuario
CNAE_DB_PASSWORD=sua_senha
```

## 🚀 Como rodar

### 1. Preparação dos bancos de dados

Crie dois bancos MySQL:

```sql
CREATE DATABASE finup CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE cnae CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 2. cnae-api

Primeiro, suba o serviço de classificação de CNAEs:

```bash
cd cnae-api
./mvnw spring-boot:run
```

A API estará disponível em `http://localhost:8081`. O Flyway cria as tabelas e popula automaticamente a base completa de CNAEs.

### 3. back-finup

Agora suba a API principal:

```bash
cd back-finup
./mvnw spring-boot:run
```

A API principal estará em `http://localhost:8080`. O Flyway aplica todas as migrations automaticamente.

> **💡 Tesseract OCR** — a leitura de comprovantes usa o Tesseract. Os dados de treinamento (`tessdata/`) já estão incluídos no repositório, nenhuma instalação adicional é necessária.

### 4. front-finup

Por fim, suba o frontend:

```bash
cd front-finup
npm install
npm start
```

O aplicativo estará acessível em `http://localhost:4200`.

### 5. Bot do Telegram (opcional)

O bot inicia automaticamente com o back-finup se o `TELEGRAM_BOT_TOKEN` estiver configurado. Para usar:

1. Crie um bot no [@BotFather](https://t.me/BotFather)
2. Adicione o token no `.env`
3. Inicie uma conversa com seu bot no Telegram

## Documentação da API

Com o back-finup rodando, acesse o Swagger UI em:

- **back-finup:** `http://localhost:8080/swagger-ui.html`
- **cnae-api:** `http://localhost:8081/swagger-ui.html`

A coleção do Postman está em `postman/FinUp-CNAE.postman_collection.json`.

## ✨ Funcionalidades

### 🔐 Autenticação e Perfil
- Cadastro completo de pessoa física com validação de CPF
- Autenticação segura com JWT
- Gestão de credenciais e perfil de usuário

### 💸 Gestão de Transações
- Lançamento manual de receitas e despesas
- Categorização automática de transações
- Edição e exclusão de lançamentos
- Filtros avançados por período, categoria e tipo
- Importação de transações via Open Finance (Pluggy)

### 🏦 Open Finance (Pluggy)
- Conexão segura com instituições financeiras
- Importação automática de transações bancárias
- Sincronização de saldo e movimentações
- Suporte a múltiplas contas

### 📊 Dashboard e Análises
- Visão geral de receitas, despesas e saldo
- Gráficos interativos de gastos por categoria (pizza, barras, linhas)
- Comparativo mensal e histórico de transações
- Indicadores financeiros personalizados

### 🤖 Inteligência Artificial
- **Análise de gastos**: insights personalizados sobre seus padrões de consumo
- **Sugestões de economia**: recomendações baseadas no seu histórico
- **OCR de comprovantes**: extrai automaticamente dados de notas fiscais e recibos
- **Categorização inteligente**: sugere categorias para novas transações

### 📱 Bot do Telegram
- Consulta de saldo e últimas transações
- Adicionar receitas e despesas via chat
- Alertas de gastos acima do orçamento
- Lembretes de contas a pagar
- Resumo diário/semanal/mensal

### 🏢 Consulta Empresarial
- Validação de CNPJ via integração com CNPJá
- Consulta de razão social, atividade e situação cadastral
- Classificação automática de CNAE em categorias

### 📄 Relatórios
- Exportação em Excel (XLSX)
- Relatórios personalizados por período
- Demonstrativos de receitas e despesas
- Análise por categoria e subcategoria

## 🛠️ Tecnologias

## 🛠️ Tecnologias

### Back-end
- **Framework:** Spring Boot 4.0.5, Spring Security, Spring Data JPA
- **Linguagem:** Java 21
- **Banco de dados:** MySQL 8+ com Flyway Migrations
- **Autenticação:** JWT com Auth0 java-jwt
- **Integrações:**
  - Spring AI (OpenAI) para análise inteligente
  - Pluggy Java SDK para Open Finance
  - Telegram Bots API para notificações
  - CNPJá API para consulta empresarial
- **OCR:** Tesseract (Tess4J) para leitura de comprovantes
- **Validações:** Caelum Stella para CPF/CNPJ
- **Documentação:** springdoc OpenAPI (Swagger)

### Front-end
- **Framework:** Angular 21 (standalone components)
- **Estilização:** Tailwind CSS 4
- **Gráficos:** Highcharts + highcharts-angular
- **Integrações:** Pluggy Connect SDK para onboarding bancário
- **Utilitários:** 
  - jwt-decode para manipulação de tokens
  - SheetJS (xlsx) para exportação de planilhas
  - RxJS para programação reativa

### DevOps & Ferramentas
- Maven para gerenciamento de dependências Java
- npm para gerenciamento de pacotes front-end
- Flyway para versionamento de banco de dados
- Lombok para redução de boilerplate

## 📚 Documentação da API

Com o back-finup rodando, explore as APIs:

- **Swagger back-finup:** `http://localhost:8080/swagger-ui.html`
- **Swagger cnae-api:** `http://localhost:8081/swagger-ui.html`

A coleção completa do Postman está disponível em `postman/FinUp-CNAE.postman_collection.json`.

## 👥 Autores

Projeto desenvolvido como Trabalho de Conclusão de Curso no **Instituto Federal de Santa Catarina (IFSC)**:

- **Alex Gabriel de Araujo**
- **Maria Eduarda da Silva Pereira**

## 🤝 Contribuindo

Contribuições são bem-vindas! Sinta-se à vontade para:

1. Fazer um fork do projeto
2. Criar uma branch para sua feature (`git checkout -b feature/MinhaFeature`)
3. Commit suas mudanças (`git commit -m 'Adiciona MinhaFeature'`)
4. Push para a branch (`git push origin feature/MinhaFeature`)
5. Abrir um Pull Request

## ⚠️ Segurança

**Importante:** Antes de fazer push para repositórios públicos:

1. Revogue as chaves expostas no arquivo `.env.example`
2. Adicione `.env` ao `.gitignore`
3. Use variáveis de ambiente ou secret managers em produção
4. Nunca commite credenciais reais

## 📝 Licença

Projeto acadêmico desenvolvido no IFSC como Trabalho de Conclusão de Curso para fins educacionais.

---

**Desenvolvido com 💙 no IFSC por Alex Gabriel de Araujo e Maria Eduarda da Silva Pereira**
