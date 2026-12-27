# ✅ TaskFlow

Aplicação full stack de gerenciamento de tarefas desenvolvida com **Java 21 e Spring Boot**, com API REST integrada a um front-end em HTML, CSS e JavaScript.

## Funcionalidades

- Criar tarefas com título e descrição
- Listar todas as tarefas cadastradas
- Marcar tarefas como concluídas ou pendentes
- Excluir tarefas
- Persistência de dados com JPA/Hibernate

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- Banco de dados H2
- HTML, CSS e JavaScript
- Maven
- Git e GitHub

## Endpoints da API

| Método | Rota | Descrição |
| --- | --- | --- |
| GET | `/tasks` | Lista todas as tarefas |
| POST | `/tasks` | Cria uma nova tarefa |
| PUT | `/tasks/{id}` | Atualiza uma tarefa |
| DELETE | `/tasks/{id}` | Exclui uma tarefa |

Exemplo de requisição:

```json
{
  "titulo": "Estudar Spring Security",
  "descricao": "Implementar autenticação com JWT",
  "concluida": false
}
```

## Como executar o projeto

Pré-requisitos: Java 21 e Maven instalados.

```bash
git clone https://github.com/Aldineia/taskflow.git
cd taskflow
mvn spring-boot:run
```

Depois acesse no navegador:

```
http://localhost:8080
```

## Estrutura do projeto

```
src/main/java
└── controller, model e repository da aplicação

src/main/resources
├── application.properties
└── static/index.html
```

## Melhorias futuras

- Autenticação de usuários com Spring Security e JWT
- Edição de título e descrição pela interface
- Filtros por tarefas pendentes e concluídas
- Testes automatizados com JUnit
- Deploy da aplicação

## Autora

**Aldinéia Alves**  
Engenheira de Software formada pela Anhanguera

- GitHub: https://github.com/Aldineia
- LinkedIn: https://www.linkedin.com/in/aldineia-alves