# Platinum

Platinum é uma loja de jogos desenvolvida como projeto acadêmico para a disciplina de Programação para Web.

## Funcionalidades

- Vitrine com os jogos cadastrados
- Pesquisa de jogos por titulo
- Pagina de detalhes com descricao, data de lançamento, preco, promocao e estoque
- Cesta de compras e confirmacao de pedidos
- Cadastro e login de usuarios
- Recuperação e alteração de senha por email
- Controle de estoque no backend
- Armazenamento de imagens dos jogos no banco de dados

## Tecnologias utilizadas

### Frontend

- Angular 22
- TypeScript 6
- Angular SSR
- RxJS
- Bootstrap v5
- Lucide Angular
- Vitest

### Backend

- Java 25
- Spring Boot 4.2
- Spring Data JPA
- Hibernate
- Spring Security Crypto
- Lombok
- PostgreSQL
- Spring Mail

## Pre-requisitos

- JDK 25
- PostgreSQL
- Node.js 20 ou superior
- npm

## Banco de dados

O backend esta configurado para usar o banco `platinum` no PostgreSQL local:

```properties
jdbc:postgresql://localhost:5432/platinum
```

Crie o banco antes de iniciar a API:

```sql
CREATE DATABASE platinum;
```

O Hibernate esta configurado com `spring.jpa.hibernate.ddl-auto=update`, portanto as tabelas podem ser criadas ou atualizadas automaticamente ao iniciar a aplicação.

## Configuração

As configuracoes locais do backend ficam em `backend/src/main/resources/application-local.properties`, portanto, crie o application-local.properties e adicione as seguintes configurações

1. senha do usuario PostgreSQL:

```properties
spring.datasource.password=SUA_SENHA
```

2. Para habilitar a recuperação de senha por email, configure o servidor SMTP e as credenciais correspondentes:

```properties
spring.mail.host=SMTP
spring.mail.port=587
spring.mail.username=SEU_EMAIL
spring.mail.password=SUA_SENHA_DE_APLICATIVO
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

* Nota: Nunca inclua esse arquivo em futuros commits.

A API utiliza a porta `8080` por padrao e o frontend esta configurado para acessar `http://localhost:8080`.

## Como Executar

* Antes de executar, certifique-se que já configurou o banco de dados e demais items, como explicado nos blocos acima. Se não forem configuradas, o sistema não funcionará.

### 2. Iniciando o backend

#### Para compilar

* No Windows:

```cmd
cd backend
./mvnw.cmd clean compile
```

* No Linux ou macOS:

```bash
cd backend
./mvnw clean compile
```

#### Para executar

* No Windows:

```cmd
./mvnw.cmd spring-boot:run
```

* No Linux ou macOS:

```bash
./mvnw spring-boot:run
```

A API ficara disponivel em `http://localhost:8080`.

### 3. Iniciando o frontend

Para adicionar dependencias:

```bash
cd frontend
npm install
```

Para executar:
```bash
cd frontend
ng serve
```

## Licença

Para duvidas em relação à licença e direitos autorais, acesse o arquivo `License`, presente no diretorio raiz do projeto.
