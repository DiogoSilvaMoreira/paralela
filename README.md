# init8\_microservices

# Red Velvet - Order Service

### Microserviço de Pedidos

===============================

## 📌 Desenvolvedores

| Nome                  | Curso | Função no Projeto     |
|:----------------------| :--- |:----------------------|
| **Gustavo Rodrigues** | Ciência da Computação | Desenvolvedor Backend |
| **Jorran Luka**       | Ciência da Computação | Desenvolvedor Backend |
| **Diogo Moreira**     | Ciência da Computação | Desenvolvedor Backend |

---

## 📌 Descrição do Projeto

Este repositório contém o microserviço **Order Service**, responsável pela criação, armazenamento e envio de eventos de pedidos dentro da arquitetura de microserviços da **Red Velvet Book Store**.
Este serviço:
- Recebe pedidos via **API REST**.
- Armazena no banco **H2 Database**.
- Publica um evento no **RabbitMQ** para outros serviços reagirem (ex: faturamento, relatórios).
- Se comunica com os demais microserviços por meio do **API Gateway**.

---

## 📌 Funcionalidades

- [x] Criar pedidos
- [x] Calcular preço total do pedido
- [x] Publicar o evento "OrderCreated" no RabbitMQ
- [x] API REST para operações principais

---

## 📌 Tecnologias Utilizadas

- **Java 17 / 21**
- **Spring Boot 3+**
- **Spring Web**
- **Spring JPA / Hibernate**
- **Spring AMQP (RabbitMQ)**
- **Maven**
- **MySQL 8**
- **RabbitMQ 3-management**
- **Docker & Docker Compose**
- **Lombok**

---

## 📌Requisitos mínimos de hardware
Para rodar o ambiente completo (Aplicação + RabbitMQ via Docker):
- Processador: Dual Core 2.0GHz ou superior.
- Memória RAM: Mínimo de 4GB livres (Recomendado 8GB total no sistema).
- Espaço em Disco: 2GB livres.

---

## 📌 instruções para compilar e executar.
OPÇÃO A: USANDO DOCKER COMPOSE (Recomendada)
   1. Instale o Docker e Docker Compose.
   2. Abra o terminal na pasta raiz deste arquivo.
   3. Execute: docker-compose up --build -d
   4. A aplicação estará disponível em: http://localhost:8080

OPÇÃO B: EXECUÇÃO MANUAL (Maven)
   1. Tenha RabbitMQ rodando localmente.
   2. Configure as credenciais em 'src/main/resources/application.properties'.
   3. Execute: mvn spring-boot:run



