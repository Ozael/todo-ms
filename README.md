# 🧩 Todo List Microservices

Arquitetura de microserviços para uma aplicação **Todo List**, construída com **Java 25**, **Spring Boot 4** e **PostgreSQL**, seguindo boas práticas de isolamento de domínio, comunicação entre serviços e preparação para produção.

> Projeto educacional com foco em **arquitetura limpa**, **evolutiva** e **realista**, sem complexidade desnecessária.

---

## 📌 Visão Geral

Atualmente, o sistema é composto por dois microserviços:

- **User Service** → gerenciamento de usuários
- **Task Service** → gerenciamento de tarefas associadas a usuários

Cada serviço possui:

- Banco de dados próprio
- Migrações com Flyway
- API REST independente
- Build e execução via Docker

---

## 🏗️ Arquitetura

[ Client ]
|
v
[ User Service ] ---- PostgreSQL (userdb)
↑
| REST (HTTP)
↓
[ Task Service ] ---- PostgreSQL (taskdb)

### Princípios adotados

- Database per Service
- Comunicação síncrona via HTTP
- Isolamento de domínio
- DTOs explícitos
- Preparado para Gateway e Auth futuramente

---

## 🧰 Stack Tecnológica

- **Java 25**
- **Spring Boot 4**
- **Spring Web**
- **Spring Data JPA**
- **PostgreSQL 16**
- **Flyway**
- **Lombok**
- **Docker & Docker Compose**
- **Maven**

---

## 📁 Estrutura do Projeto

```bash
todo-microservices/
│
├── user-service/
│ ├── src/main/java/dev/ozael/user_service/
│ │ ├── controller
│ │ ├── dto
│ │ ├── entity
│ │ ├── repository
│ │ ├── service
│ │ └── config
│ └── Dockerfile
│
├── task-service/
│ ├── src/main/java/dev/ozael/task_service/
│ │ ├── controller
│ │ ├── dto
│ │ ├── entity
│ │ ├── repository
│ │ ├── service
│ │ ├── client
│ │ └── config
│ └── Dockerfile
│
└── docker/
└── docker-compose.yml
```

---

## ▶️ Como Executar

### 1️⃣ Pré-requisitos

- Java 25
- Maven 3.9+
- Docker
- Docker Compose

---

### 2️⃣ Build dos serviços

Execute em cada serviço:

```bash
mvn clean package -DskipTests
```

### 3️⃣ Subir o ambiente completo

Na pasta docker/:

```bash
docker compose up --build
```

### 🔌 Portas e Serviços

| Serviço           | Porta | Banco  |
| ----------------- | ----- | ------ |
| User Service      | 8081  | userdb |
| Task Service      | 8082  | taskdb |
| PostgreSQL (User) | 5433  | —      |
| PostgreSQL (Task) | 5434  | —      |

### 📡 Endpoints Principais

### 🔹 User Service

Criar usuário

POST /users

```json
{
  "name": "Ozael",
  "email": "ozael@email.com",
  "password": "12345678"
}
```

Buscar usuário por ID

GET /users/{id}

### 🔹 Task Service

Criar tarefa
POST /tasks

```json
{
  "title": "Estudar microservices",
  "description": "Spring Boot 4 + Java 25",
  "userId": "UUID"
}
```

O Task Service valida a existência do usuário via chamada HTTP ao User Service.

## 🛣️ Roadmap

Próximos passos planejados:

- [ ] API Gateway (Spring Cloud Gateway)
- [ ] Autenticação JWT
- [ ] Service Discovery
- [ ] Observabilidade (Actuator + Prometheus)
- [ ] Circuit Breaker (Resilience4j)
- [ ] Comunicação assíncrona (Kafka ou RabbitMQ)
- [ ] Testes de contrato (Spring Cloud Contract)
