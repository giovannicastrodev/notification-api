# Notification API 🚀

API desenvolvida para simular um sistema de agendamento de notificações assíncronas utilizando **Spring Boot**.

## 🛠️ Tecnologias
- Java 17
- Spring Boot 3
- Spring Data JPA
- H2 Database (Em memória)
- Lombok

## 💡 O que eu aprendi
- **Processamento Assíncrono:** Uso da anotação `@Async` para liberar o usuário enquanto o sistema processa o envio em background.
- **Arquitetura em Camadas:** Divisão clara entre Controller, Service, DTO e Repository.
- **Spring Proxy:** Entendimento de como o Spring gerencia chamadas assíncronas entre diferentes classes.

## ⚙️ Como rodar
1. Clone o repositório.
2. Execute o projeto via VS Code ou terminal (`./mvnw spring-boot:run`).
3. Acesse o console do banco em: `http://localhost:8080/h2-console`