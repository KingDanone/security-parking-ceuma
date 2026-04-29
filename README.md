# Security Parking CEUMA API

API para controle de acesso e monitoramento de estacionamento, desenvolvida com Spring Boot e Java 21.

## 🚀 Status do Projeto
O sistema encontra-se no final da fase de **MVP (Minimum Viable Product)**, com todas as funcionalidades core de entrada, saída e gestão de usuários operacionais e validadas por testes automatizados.

## 🛠 Tecnologias Utilizadas
- **Java 21** & **Spring Boot 4.0.5**
- **Spring Data JPA** & **Hibernate**
- **MySQL 8.0** (Produção) & **H2 Database** (Testes)
- **Springdoc OpenAPI** (Swagger UI)
- **Lombok** & **Jakarta Validation**
- **Docker** & **Docker Compose**

## 📌 Roadmap de Desenvolvimento

### Concluído (MVP)
- [x] **Fase 1: Configuração Inicial** (Docker, H2, MySQL).
- [x] **Fase 2: Módulo de Eventos** (Processamento de entrada/saída com idempotência).
- [x] **Fase 3: Módulo de Registros** (Consultas, filtros por placa/data e monitoramento em tempo real).
- [x] **Fase 4: Gestão de Vínculos** (CRUDs de Pessoa, Veículo, Role e associações).

### Em Planejamento / Próximas Etapas
- [ ] **Fase 5: Robustez Operacional** (Tratamento Global de Erros e Paginação de Registros).
- [ ] **Fase 6: Segurança & Auditoria** (Spring Security + JWT, Soft Delete avançado e Auditoria JPA).
- [ ] **Fase 7: Inteligência de Negócio** (Dashboards de ocupação, cálculo de tempo por Role e relatórios).

## 📖 Documentação (Swagger)
Com a aplicação rodando, acesse:
`http://localhost:8080/swagger-ui.html`

## 🧪 Testes
Para executar a suíte de testes (30 testes atuais):
```bash
mvn test
```

---
*Desenvolvido seguindo práticas de TDD (Test Driven Development).*
