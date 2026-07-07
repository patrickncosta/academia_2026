# academia_2026

Trabalho prático da disciplina de Desenvolvimento Back-End, que envolve a criação de uma API REST para gestão de uma academia

## Alunos
- Kauan Eduardo da Silveira
- Patrick Nunes Costa

## Tecnologias

- Java 21
- Spring Boot 3.5.11
- Spring Web
- Spring Data JPA
- Spring Security
- JWT Bearer Token
- HATEOAS
- Swagger
- Flyway
- MySQL
- H2 para testes
- Maven

## Banco MySQL

Configuracao padrao no perfil `dev`:

```properties
database=academia
username=root
password=root
```

Se precisar mudar usuario, senha ou URL, use variaveis de ambiente:

```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="root"
$env:DB_URL="jdbc:mysql://localhost:3306/academia?createDatabaseIfNotExist=true&allowPublicKeyRetrieval=true&useSSL=false&useTimezone=true&serverTimezone=UTC"
```

As tabelas e os dados iniciais sao criados pelo Flyway em `src/main/resources/db/migration`.
O arquivo `V3__inserindo_dados_iniciais.sql` insere usuarios, roles, alunos, planos, matricula, treino e exercicios iniciais.

## Como rodar

Na pasta do projeto:

```powershell
cd C:\Users\Petricks\Documents\graduacao\7periodo\back-end\academia_2026
.\mvnw.cmd spring-boot:run
```

Para rodar os testes:

```powershell
.\mvnw.cmd test
```

## Swagger

Com a aplicacao rodando:

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/api-docs`

No Swagger, clique em `Authorize` e informe:

```text
Bearer SEU_TOKEN
```

## Logins iniciais

```json
{
  "email": "admin@academia.com",
  "senha": "admin123"
}
```

```json
{
  "email": "professor@academia.com",
  "senha": "prof123"
}
```

```json
{
  "email": "recepcao@academia.com",
  "senha": "123456"
}
```

## Endpoints principais

Autenticacao:

- `POST /auth/register`
- `POST /auth/login`

Usuarios:

- `GET /usuarios`
- `GET /usuarios/{id}`
- `PUT /usuarios/{id}`
- `DELETE /usuarios/{id}`

Alunos:

- `POST /alunos`
- `GET /alunos`
- `GET /alunos/{id}`
- `PUT /alunos/{id}`
- `DELETE /alunos/{id}`
- `PATCH /alunos/{id}/ativar`
- `PATCH /alunos/{id}/inativar`

Planos:

- `POST /planos`
- `GET /planos`
- `GET /planos/{id}`
- `PUT /planos/{id}`
- `DELETE /planos/{id}`
- `PATCH /planos/{id}/ativar`
- `PATCH /planos/{id}/inativar`

Matriculas:

- `POST /matriculas`
- `GET /matriculas`
- `GET /matriculas/{id}`
- `GET /matriculas/aluno/{alunoId}`
- `PUT /matriculas/{id}`
- `DELETE /matriculas/{id}`
- `PATCH /matriculas/{id}/cancelar`

Treinos:

- `POST /treinos`
- `GET /treinos`
- `GET /treinos/{id}`
- `GET /treinos/aluno/{alunoId}`
- `PUT /treinos/{id}`
- `DELETE /treinos/{id}`
- `PATCH /treinos/{id}/ativar`
- `PATCH /treinos/{id}/inativar`

Exercicios:

- `POST /exercicios`
- `GET /exercicios`
- `GET /exercicios/{id}`
- `GET /exercicios/treino/{treinoId}`
- `PUT /exercicios/{id}`
- `DELETE /exercicios/{id}`

## Entidades

- `Usuario`: nome, email, senha criptografada e role.
- `Aluno`: dados pessoais, CPF unico e status.
- `Plano`: nome, descricao, valor mensal, duracao e status.
- `Matricula`: vincula aluno e plano, com datas e status.
- `Treino`: vincula aluno e professor, com objetivo e status.
- `Exercicio`: pertence a um treino e descreve series, repeticoes, carga e observacoes.

## JWT

Os endpoints `/auth/register` e `/auth/login` sao publicos.
Os demais endpoints exigem token JWT no header:

```http
Authorization: Bearer SEU_TOKEN
```

As senhas sao gravadas com BCrypt. O token possui as roles no claim `authorities`.

## HATEOAS

Os retornos principais possuem links para navegacao, como:

- `self`
- listagem geral do recurso
- atualizar
- deletar, inativar ou cancelar
- ativar ou inativar quando existir
- links relacionados, como aluno -> matricula/treinos e treino -> exercicios

## Estrutura

```text
src/main/java/br/ifmg/academia_2026
  config
  constants
  dto
  entities
  repositories
  resources
  resources/exception
  security
  service
  service/exception
```
