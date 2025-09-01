# 📌 API de Gerenciamento de Tarefas

## Descrição
Este projeto é uma **API REST** desenvolvida em **Spring Boot 3**, com integração ao banco de dados **MySQL** via **Spring Data JPA**, como parte do trabalho da disciplina de Desenvolvimento Web Back-end.  


## Tecnologias Utilizadas
- Java 17
- Spring Boot 3.2.x
- Spring Data JPA
- MySQL
- Hibernate
- Maven

## Funcionalidades
- ✅ Criar tarefa
- ✅ Listar todas as tarefas
- ✅ Buscar tarefa por ID
- ✅ Atualizar tarefa
- ✅ Deletar tarefa

## Endpoints da API

### POST /api/tarefas
Cria uma nova tarefa.

**Body (JSON ):**
```json
{
    "nome": "Nome da tarefa",
    "dataEntrega": "2025-12-12",
    "responsavel": "Nome do responsável"
}
```
### GET /api/tarefas
Lista todas as tarefas cadastradas.

**Exemplo de Resposta (JSON):**
```json
[
    {
        "id": 1,
        "nome": "Desenvolvimento da API",
        "dataEntrega": "2025-12-12",
        "responsavel": "João 1234"
    },
    {
        "id": 2,
        "nome": "Estudar Spring Boot",
        "dataEntrega": "2025-09-01",
        "responsavel": "Maria"
    }
]
```

### GET /api/tarefas{id}
Busca uma tarefa específica pelo ID.

**Exemplo de Resposta (JSON):**
```json
{
    "id": 2,
    "nome": "Estudar Spring Boot",
    "dataEntrega": "2025-09-01",
    "responsavel": "Maria"
}
```

### PUT /api/tarefas{id}
Atualiza uma tarefa existente.

**Body (JSON ):**
```json
{
    "nome": "Nome da tarefa atualizado",
    "dataEntrega": "2025-10-15",
    "responsavel": "Nome do responsável atualizado"
}
```

### DELETE /api/tarefas{id}
Remove uma tarefa.

## Como Executar
- Clone o repositório:
```bash
git clone https://github.com/seu-usuario/api-tarefas.git
```
- Configure o MySQL e crie o banco api_tarefas:
  - Você pode fazer isso usando a linha de comando do MySQL ou uma ferramenta de gerenciamento como o MySQL Workbench.
```bash
CREATE DATABASE api_tarefas;
```
- Ajuste as configurações em application.properties
  - Abra o arquivo src/main/resources/application.properties e atualize as informações de conexão do banco de dados com suas credenciais.
```bash
spring.datasource.url=jdbc:mysql://localhost:3306/api_tarefas
spring.datasource.username=seu_usuario_mysql
spring.datasource.password=sua_senha_mysql
spring.jpa.hibernate.ddl-auto=update
```
- Execute a aplicação:
```bash
mvn spring-boot:run
```
- A API estará disponível em: http://localhost:8080

