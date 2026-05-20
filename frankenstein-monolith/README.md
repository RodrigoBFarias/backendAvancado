# Atividade: Diagnostico do Monolito Frankenstein

Este projeto refatora o gerenciador de autores e livros aplicando Spring Data, Spring Security, SOLID, arquitetura hexagonal e testes.

## O que foi corrigido

### Task 1: N+1 no banco

- `Author.books` deixou de usar `FetchType.EAGER` por padrao.
- `AuthorRepository.findAllWithBooks()` usa `left join fetch` para carregar autores e livros em uma unica consulta.
- `DatabaseSeeder` popula o banco H2 com 50 autores e 3 livros por autor.
- `AuthorRepositoryTest` valida que autores e livros sao carregados com apenas uma query.

### Task 2: Seguranca com JWT

- `SecurityConfig` nao usa mais `permitAll()` para tudo.
- `DELETE /authors/{id}` exige usuario autenticado com role `ADMIN`.
- `POST /auth/login` gera um token JWT.
- Usuario, senha e segredo JWT sao configurados por variaveis/propriedades, sem senha fixa dentro do codigo Java.

Variaveis aceitas:

```bash
APP_ADMIN_USERNAME=admin
APP_ADMIN_PASSWORD=admin123
JWT_SECRET=frankenstein-secret-key-change-me
```

### Task 3: Controller fino, DTOs e arquitetura

- `AuthorController` ficou responsavel apenas pela camada HTTP.
- `AuthorService` concentra o caso de uso de autores.
- `CpfValidator` e `IncomeTaxCalculator` isolam regras de dominio.
- DTOs foram implementados como records em `controller.dto`.
- `AuthorRepositoryPort` define a porta de persistencia e `JpaAuthorRepositoryAdapter` adapta o Spring Data JPA.

## Como rodar

```bash
mvn spring-boot:run
```

H2 Console:

```text
http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:testdb
```

## Como testar

```bash
mvn test
```

## Login e uso da API

Gerar token:

```bash
curl -X POST http://localhost:8080/auth/login ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"admin\",\"password\":\"admin123\"}"
```

Listar autores:

```bash
curl http://localhost:8080/authors ^
  -H "Authorization: Bearer SEU_TOKEN"
```

Excluir autor como ADMIN:

```bash
curl -X DELETE http://localhost:8080/authors/1 ^
  -H "Authorization: Bearer SEU_TOKEN"
```
