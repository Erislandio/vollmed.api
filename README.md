# Vollmed API

Vollmed API é uma aplicação RESTful desenvolvida em Java com **Spring Boot** para gerenciar uma clínica médica, permitindo o cadastro de médicos e pacientes.

## 🚀 Tecnologias Utilizadas
- **Java** 17+
- **Spring Boot** 3 (Spring Web, Spring Data JPA, Validation)
- **MySQL**
- **Flyway** (Migrations de Banco de Dados)
- **Lombok**
- **Docker e Docker Compose**
- **Maven**

## 📦 Estrutura do Projeto
O projeto utiliza os padrões Rest de MVC, com Controllers, Models (Entidades e Records para DTO), Repositories e integração rápida com banco relacional via JPA/Hibernate.

## 🛠️ Como executar o projeto localmente

### 1. Pré-requisitos
- JDK instalado (17 ou superior)
- Maven
- Docker e Docker Compose

### 2. Subindo o Banco de Dados com Docker
O projeto já conta com um `docker-compose.yml` configurado contendo o **MySQL** e o **phpMyAdmin** para visualizar os dados.

Dentro da pasta raiz, execute:
```bash
docker-compose up -d
```
> O Banco de Dados estará rodando na porta `3306`.
> A interface do phpMyAdmin estará disponível em http://localhost:8080 (Usuário: `root` | Senha: `root`).

### 3. Executando a Aplicação API
O projeto utiliza o **Flyway**, portanto a estrutura do banco de dados (tabelas e colunas) será criada de forma totalmente automática assim que a aplicação iniciar.

Inicie a aplicação utilizando a sua IDE ou o comando no terminal:
```bash
./mvnw spring-boot:run
```

A API estará rodando seguindo seu profile `dev` na porta `3000`: http://localhost:3000

## 📌 Principais Funcionalidades / Endpoints

### Médicos (`/medicos`)
- **`POST /medicos`**: Cadastro de novos médicos informando dados pessoais (Nome, Email, CRM, Telefone), Especialidade Médica e Endereço detalhado.

### Pacientes (`/pacientes`)
- **`POST /pacientes`**: Cadastro de novos pacientes informando os dados (Nome, Email, Telefone, CPF) além do Endereço detalhado.

---
*Este projeto foi inicializado utilizando o Spring Initializr e desenvolvido visando a exploração das modernas utilidades do ecossistema do Spring com o banco de dados MySQL.*
