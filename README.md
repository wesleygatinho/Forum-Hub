# Forum Hub - API REST

API REST para um forum de discussao, desenvolvida com Spring Boot. Permite que usuarios registrados criem topicos de discussao vinculados a cursos, respondam topicos e gerenciem seus conteudos com controle de autoria.

---

## Indice

- [Tecnologias](#tecnologias)
- [Arquitetura do Projeto](#arquitetura-do-projeto)
- [Diagrama do Banco de Dados](#diagrama-do-banco-de-dados)
- [Pre-requisitos](#pre-requisitos)
- [Configuracao e Execucao](#configuracao-e-execucao)
- [Endpoints da API](#endpoints-da-api)
  - [Autenticacao](#autenticacao)
  - [Cursos](#cursos)
  - [Topicos](#topicos)
- [Regras de Negocio](#regras-de-negocio)
- [Tratamento de Erros](#tratamento-de-erros)
- [Estrutura de Pastas](#estrutura-de-pastas)

---

## Tecnologias

| Tecnologia | Versao | Finalidade |
|---|---|---|
| Java | 17 | Linguagem principal |
| Spring Boot | 4.0.3 | Framework backend |
| Spring Security | - | Autenticacao e autorizacao |
| Spring Data JPA | - | Persistencia de dados |
| MySQL | - | Banco de dados relacional |
| Flyway | - | Versionamento e migracoes do banco |
| JWT (jjwt) | 0.11.5 | Tokens de autenticacao |
| MapStruct | 1.6.3 | Mapeamento DTO/Entidade |
| Lombok | 1.18.30 | Reducao de boilerplate |
| Maven | - | Gerenciador de dependencias |
| Bean Validation | - | Validacao de dados de entrada |

---

## Arquitetura do Projeto

O projeto segue a arquitetura em camadas:

```
Controller  -->  Service  -->  Repository  -->  Database
    |                |
    v                v
   DTO            Mapper
```

- **Controller**: Recebe as requisicoes HTTP e delega para o Service.
- **Service**: Contem a logica de negocio (validacoes, autorizacao, regras).
- **Repository**: Camada de acesso ao banco de dados via Spring Data JPA.
- **Mapper**: Conversao entre DTOs e Entidades usando MapStruct.
- **DTO**: Objetos de transferencia de dados para entrada e saida da API.
- **Exception**: Tratamento global de erros com respostas padronizadas.

---

## Diagrama do Banco de Dados

O banco de dados possui 6 tabelas, gerenciadas via Flyway:

```
+-------------+       +-------------+       +-------------+
|   CURSOS    |       |   TOPICOS   |       |  RESPOSTAS  |
|-------------|       |-------------|       |-------------|
| ID (PK)     |<------| CURSO_ID(FK)|       | ID (PK)     |
| NOME        |       | ID (PK)     |<------| TOPICO_ID(FK|
| CATEGORIA   |       | TITULO      |       | MENSAGEM    |
+-------------+       | MENSAGEM    |       | DATA_CRIACAO|
                      | DATA_CRIACAO|       | SOLUCAO     |
+-------------+       | STATUS      |       | AUTOR_ID(FK)|
|  USUARIOS   |<------| AUTOR_ID(FK)|       +-------------+
|-------------|       +-------------+
| ID (PK)     |
| NOME        |       +----------------+    +-------------+
| EMAIL (UK)  |<------| USUARIOS_PERFIS|    |   PERFIS    |
| SENHA       |       |----------------|    |-------------|
+-------------+       | USUARIO_ID(FK) |    | ID (PK)     |
                      | PERFIL_ID (FK) |--->| NOME (UK)   |
                      +----------------+    +-------------+
```

**Categorias de Curso**: `PROGRAMACAO`, `FRONT_END`, `DATA_SCIENCE`, `INFRAESTRUTURA`, `UX_DESIGN`, `INOVACAO_GESTAO`

**Status de Topico**: `NAO_RESPONDIDO`, `NAO_SOLUCIONADO`, `SOLUCIONADO`, `FECHADO`

---

## Pre-requisitos

- **Java 17** ou superior
- **Maven 3.8+**
- **MySQL 8+**

---

## Configuracao e Execucao

### 1. Clonar o repositorio

```bash
git clone <url-do-repositorio>
cd forum-hub-wesley
```

### 2. Configurar o banco de dados

Crie um banco de dados MySQL:

```sql
CREATE DATABASE forum_hub;
```

### 3. Configurar as variaveis de ambiente

Configure as seguintes variaveis de ambiente no seu sistema ou em um arquivo `.env`:

| Variavel | Descricao | Exemplo |
|---|---|---|
| `DB_URL` | URL de conexao JDBC | `jdbc:mysql://localhost:3306/forum_hub` |
| `DB_USERNAME` | Usuario do banco | `root` |
| `DB_PASSWORD` | Senha do banco | `sua_senha` |
| `JWT_SECRET` | Chave secreta para gerar tokens JWT | `uma_chave_secreta_segura` |

### 4. Executar a aplicacao

```bash
./mvnw spring-boot:run
```

O Flyway criara automaticamente todas as tabelas na primeira execucao.

### 5. Acessar a API

A API estara disponivel em `http://localhost:8080`.

---

## Endpoints da API

### Autenticacao

Endpoints publicos (nao requerem token):

#### POST /autenticacao/registrar

Registra um novo usuario.

**Request Body:**
```json
{
    "nome": "Wesley",
    "email": "wesley@email.com",
    "senha": "123456"
}
```

**Response (201 Created):**
```json
{
    "id": 1,
    "nome": "Wesley",
    "email": "wesley@email.com"
}
```

---

#### POST /autenticacao/login

Autentica o usuario e retorna um token JWT.

**Request Body:**
```json
{
    "email": "wesley@email.com",
    "senha": "123456"
}
```

**Response (200 OK):**
```json
{
    "token": "eyJhbGciOiJIUzI1NiIs..."
}
```

---

### Cursos

Endpoints protegidos (requerem token no header `Authorization: Bearer <token>`):

#### POST /curso

Cadastra um novo curso.

**Request Body:**
```json
{
    "nome": "Java e Spring Boot",
    "categoria": "PROGRAMACAO"
}
```

**Categorias disponiveis:**
`PROGRAMACAO`, `FRONT_END`, `DATA_SCIENCE`, `INFRAESTRUTURA`, `UX_DESIGN`, `INOVACAO_GESTAO`

**Response (201 Created):**
```json
{
    "id": 1,
    "nome": "Java e Spring Boot",
    "categoria": "PROGRAMACAO"
}
```

---

### Topicos

Todos os endpoints de topicos sao protegidos (requerem token no header `Authorization: Bearer <token>`):

#### POST /topicos

Cria um novo topico. O autor e automaticamente atribuido ao usuario autenticado.

**Request Body:**
```json
{
    "titulo": "Duvida sobre JPA",
    "mensagem": "Como funciona o mapeamento de entidades?",
    "cursoId": 1
}
```

**Response (201 Created):**
```json
{
    "id": 1,
    "titulo": "Duvida sobre JPA",
    "mensagem": "Como funciona o mapeamento de entidades?",
    "dataCriacao": "2026-02-22T12:00:00",
    "status": "NAO_RESPONDIDO",
    "autor": "Wesley",
    "cursoId": 1,
    "cursoNome": "Java e Spring Boot"
}
```

---

#### GET /topicos

Lista todos os topicos com paginacao.

**Parametros de Query (opcionais):**

| Parametro | Descricao | Padrao |
|---|---|---|
| `page` | Numero da pagina (0-indexed) | `0` |
| `size` | Quantidade de itens por pagina | `10` |
| `sort` | Campo e direcao de ordenacao | `ASC` |

**Exemplo:** `GET /topicos?page=0&size=5&sort=dataCriacao,desc`

**Response (200 OK):**
```json
{
    "content": [
        {
            "id": 1,
            "titulo": "Duvida sobre JPA",
            "mensagem": "Como funciona o mapeamento de entidades?",
            "dataCriacao": "2026-02-22T12:00:00",
            "status": "NAO_RESPONDIDO",
            "autor": "Wesley",
            "cursoId": 1,
            "cursoNome": "Java e Spring Boot"
        }
    ],
    "totalElements": 1,
    "totalPages": 1,
    "size": 10,
    "number": 0
}
```

---

#### GET /topicos/{id}

Retorna os detalhes de um topico especifico.

**Response (200 OK):**
```json
{
    "id": 1,
    "titulo": "Duvida sobre JPA",
    "mensagem": "Como funciona o mapeamento de entidades?",
    "dataCriacao": "2026-02-22T12:00:00",
    "status": "NAO_RESPONDIDO",
    "autor": "Wesley",
    "cursoId": 1,
    "cursoNome": "Java e Spring Boot"
}
```

---

#### PUT /topicos/{id}

Atualiza um topico existente. Somente o autor do topico pode edita-lo.

**Request Body:**
```json
{
    "titulo": "Duvida sobre JPA - Atualizado",
    "mensagem": "Como funciona o mapeamento de entidades com relacionamentos?",
    "cursoId": 1
}
```

**Response (200 OK):**
```json
{
    "id": 1,
    "titulo": "Duvida sobre JPA - Atualizado",
    "mensagem": "Como funciona o mapeamento de entidades com relacionamentos?",
    "dataCriacao": "2026-02-22T12:00:00",
    "status": "NAO_RESPONDIDO",
    "autor": "Wesley",
    "cursoId": 1,
    "cursoNome": "Java e Spring Boot"
}
```

---

#### DELETE /topicos/{id}

Deleta um topico. Somente o autor do topico pode deleta-lo.

**Response:** `204 No Content`

---

## Regras de Negocio

1. **Titulos e mensagens unicos**: Nao e permitido criar um topico com a mesma combinacao de titulo e mensagem de um topico ja existente.
2. **Controle de autoria**: Somente o autor de um topico pode edita-lo ou deleta-lo.
3. **Cursos unicos**: Nao e permitido cadastrar dois cursos com o mesmo nome.
4. **Usuarios unicos**: O email do usuario e unico no sistema.
5. **Autor automatico**: O autor do topico e automaticamente extraido do token JWT do usuario autenticado.
6. **Status inicial**: Todo topico criado recebe o status `NAO_RESPONDIDO` automaticamente.

---

## Tratamento de Erros

A API retorna respostas padronizadas para erros:

| Codigo HTTP | Cenario |
|---|---|
| `400 Bad Request` | Dados de entrada invalidos (campos obrigatorios, formato incorreto) |
| `401 Unauthorized` | Token JWT ausente, invalido ou expirado |
| `403 Forbidden` | Usuario sem permissao para a acao (ex: editar topico de outro autor) |
| `404 Not Found` | Recurso nao encontrado (topico, curso ou usuario inexistente) |
| `409 Conflict` | Violacao de regra de unicidade (topico duplicado, email ja cadastrado) |

---

## Estrutura de Pastas

```
src/main/java/forum_hub/wesley/
|-- config/
|   |-- SecurityConfig.java           # Configuracao do Spring Security
|   |-- security/
|       |-- JwtUtil.java              # Utilitario para gerar e validar tokens JWT
|       |-- JwtAuthenticationFilter.java  # Filtro de autenticacao JWT
|
|-- controller/
|   |-- AutenticacaoController.java   # Endpoints de registro e login
|   |-- CursoController.java         # Endpoints de cursos
|   |-- TopicoController.java        # Endpoints de topicos (CRUD completo)
|
|-- dto/
|   |-- auth/
|   |   |-- LoginRequestDTO.java     # Dados de entrada para login
|   |   |-- LoginResponseDTO.java    # Token JWT de resposta
|   |-- curso/
|   |   |-- CursoCreateDTO.java      # Dados para criacao de curso
|   |   |-- CursoResponseDTO.java    # Dados de resposta de curso
|   |-- topico/
|   |   |-- TopicoCreateDTO.java     # Dados para criacao de topico
|   |   |-- TopicoUpdateDTO.java     # Dados para atualizacao de topico
|   |   |-- TopicoResponseDTO.java   # Dados de resposta de topico
|   |-- usuario/
|       |-- UsuarioCreateDTO.java    # Dados para registro de usuario
|       |-- UsuarioResponseDTO.java  # Dados de resposta de usuario
|
|-- enums/
|   |-- CategoriaCursoEnum.java      # Categorias de curso
|   |-- StatusTopicoEnum.java        # Status de topico
|
|-- exception/
|   |-- ErrorResponse.java           # Modelo padrao de resposta de erro
|   |-- TratadorDeErros.java         # Handler global de excecoes
|   |-- ValidacaoException.java      # Excecao customizada de validacao
|   |-- ResourceNotFoundException.java  # Excecao de recurso nao encontrado
|
|-- mapper/
|   |-- CursoMapper.java             # Mapeamento Curso <-> DTO
|   |-- TopicoMapper.java            # Mapeamento Topico <-> DTO
|
|-- models/
|   |-- Curso.java                   # Entidade Curso
|   |-- Perfil.java                  # Entidade Perfil
|   |-- Resposta.java                # Entidade Resposta
|   |-- Topico.java                  # Entidade Topico
|   |-- Usuario.java                 # Entidade Usuario
|
|-- repository/
|   |-- CursoRepository.java         # Repositorio de cursos
|   |-- TopicoRepository.java        # Repositorio de topicos
|   |-- UsuarioRepository.java       # Repositorio de usuarios
|
|-- service/
|   |-- CursoService.java            # Logica de negocio de cursos
|   |-- TopicoService.java           # Logica de negocio de topicos
|   |-- UsuarioService.java          # Logica de negocio de usuarios
|
|-- WesleyApplication.java           # Classe principal da aplicacao

src/main/resources/
|-- application.properties            # Configuracoes da aplicacao
|-- db/migration/
    |-- V1__create_tables.sql         # Migracao: criacao de todas as tabelas
```

---

## Autor

Desenvolvido por **Wesley**.
