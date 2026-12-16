# Gerenciador Escolar

API REST para gestão escolar: alunos, professores, secretários, turmas, disciplinas, provas e boletins. O cálculo das médias do boletim é feito no próprio banco de dados, com procedures e triggers criadas pela aplicação.

## Tecnologias

![Java](https://img.shields.io/badge/Java_17-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot_3.1-6DB33F?logo=springboot&logoColor=white)
![Spring Data JPA](https://img.shields.io/badge/Spring_Data_JPA-6DB33F?logo=spring&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?logo=mysql&logoColor=white)
![H2](https://img.shields.io/badge/H2-1E3A8A)
![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white)

- Java 17 e Spring Boot 3
- Spring Web e Spring Data JPA
- Lombok
- H2 em memória para desenvolvimento e MySQL para as procedures e triggers

## Funcionalidades

- CRUD de **alunos**, **professores**, **secretários** e **usuários**
- CRUD de **turmas**, **disciplinas** e **provas**
- **Boletim** por turma, com média calculada automaticamente
- Criação de **procedures** e **triggers** no banco para gerar e atualizar médias
- CORS liberado para consumo por um front-end

## Endpoints

| Recurso | Rota base | Operações |
| --- | --- | --- |
| Alunos | `/aluno` | listar, buscar por id, criar, editar, excluir |
| Professores | `/professor` | listar, buscar por id, criar, editar, excluir |
| Secretários | `/secretario` | listar, buscar por id, criar, editar, excluir |
| Usuários | `/usuario` | listar, buscar por id, criar, editar, excluir |
| Turmas | `/turma` | listar, buscar por id, criar, editar, excluir |
| Disciplinas | `/disciplina` | listar, buscar por id, criar, editar, excluir |
| Provas | `/prova` | listar, buscar por id, criar, editar, excluir |
| Boletins | `/boletim` | listar, buscar por id, criar e editar por turma (`/{turma_id}`), excluir |
| Médias | `/procedure/boletim/{id_disciplina}` | médias da disciplina calculadas pela procedure |

## Estrutura

```
src/main/java/com/gerenciamento/gerenciamento
├── controller      # rotas da API
├── Service         # regras de negócio
│   └── BancoDeDados  # criação de procedures e triggers
├── repository      # interfaces JPA
└── model           # entidades e DTOs
```

## Respostas de erro

Buscar um registro por um id que não existe responde `404 Not Found`.

## Como rodar

Pré-requisitos: Java 17 (o Maven Wrapper já vem no projeto).

```bash
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`. O console do H2 fica em `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:projetodb`, usuário `sa`).

Para usar as procedures e triggers, é preciso um MySQL local com o banco `gerenciamentoescolar`. Se você tiver Docker, ele sobe com:

```bash
docker compose up -d
```

---

Desenvolvido por [Heloísa Fogaça](https://github.com/heloisaFogaca).
