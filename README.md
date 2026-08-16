# Insurance Fintech Platform

Projeto educacional em Java 21 + Spring Boot para estudar, de forma incremental, engenharia de software aplicada a seguros e serviços financeiros.

## Objetivo

Começar como um monólito modular simples e evoluir gradualmente para:

- Clean Code / SOLID
- Design Patterns
- TDD
- Spring Security / OAuth2
- PostgreSQL e depois outros bancos
- Redis
- Kafka
- idempotência, retry, DLQ e Outbox
- pagamentos e conciliação
- microsserviços
- Docker / Kubernetes
- observabilidade
- AWS
- frontend web

## Domínio inicial

O sistema representa uma plataforma fictícia de seguros de automóvel.

Fluxo inicial:

Cliente -> Veículo -> Cotação -> Apólice

Pagamentos e sinistros entram nas próximas evoluções.

## Arquitetura inicial

A aplicação começa como um único deploy, mas com separação clara de responsabilidades:

```text
com.example.insurance
├── api
├── application
├── domain
└── infrastructure
```

A ideia é evitar microserviços prematuros. Quando houver uma razão arquitetural para separar módulos, eles podem ser extraídos.

## Rodando

Requisitos:

- JDK 21
- Maven 3.9+
- Docker

Suba o banco:

```bash
docker compose up -d postgres
```

Rode a aplicação:

```bash
./mvnw spring-boot:run
```

Ou:

```bash
mvn spring-boot:run
```

API:

```text
http://localhost:8080/api
```

Actuator:

```text
http://localhost:8080/actuator/health
```

## Primeiros endpoints

### Clientes

```http
POST /api/customers
GET  /api/customers/{id}
GET  /api/customers
```

### Veículos

```http
POST /api/vehicles
GET  /api/vehicles/{id}
GET  /api/vehicles?customerId={customerId}
```

### Cotações

```http
POST /api/quotes
GET  /api/quotes/{id}
```

## Exemplo

Criar cliente:

```json
{
  "name": "João da Silva",
  "document": "12345678900",
  "email": "joao@example.com"
}
```

Criar veículo:

```json
{
  "customerId": "UUID_DO_CLIENTE",
  "plate": "ABC1D23",
  "brand": "Toyota",
  "model": "Corolla",
  "manufactureYear": 2024,
  "modelYear": 2025,
  "value": 120000.00
}
```

Criar cotação:

```json
{
  "customerId": "UUID_DO_CLIENTE",
  "vehicleId": "UUID_DO_VEICULO",
  "coverageType": "COMPREHENSIVE"
}
```

## Roadmap sugerido

### Fase 1
- [x] Projeto base
- [x] Clientes
- [x] Veículos
- [x] Cotação simples
- [x] PostgreSQL
- [x] Flyway
- [x] Docker
- [x] Actuator

### Fase 2
- [ ] TDD
- [ ] validações
- [ ] tratamento global de erros
- [ ] paginação
- [ ] documentação OpenAPI
- [ ] autenticação/autorização

### Fase 3
- [ ] Redis
- [ ] cache de cotação
- [ ] invalidação de cache
- [ ] métricas

### Fase 4
- [ ] Apólice
- [ ] pagamento
- [ ] idempotência
- [ ] webhook
- [ ] conciliação
- [ ] estorno
- [ ] ledger

### Fase 5
- [ ] Kafka
- [ ] eventos de domínio
- [ ] Outbox Pattern
- [ ] retry
- [ ] DLQ
- [ ] processamento assíncrono

### Fase 6
- [ ] separar módulos em microsserviços
- [ ] API Gateway
- [ ] service discovery, se fizer sentido
- [ ] contratos entre serviços

### Fase 7
- [ ] Kubernetes
- [ ] probes
- [ ] ConfigMap
- [ ] Secrets
- [ ] HPA
- [ ] observabilidade

### Fase 8
- [ ] AWS
- [ ] CI/CD
- [ ] infraestrutura
- [ ] frontend

## Frontend futuro

A API foi desenhada para ser consumida por um frontend separado.

Uma evolução natural:

```text
frontend/
  Angular ou React

backend/
  Spring Boot
```

Não coloque frontend dentro do Spring Boot agora. Isso mantém a fronteira HTTP clara e permite estudar CORS, autenticação, contratos de API e deploy separado posteriormente.

## Regra de estudo

Não tente implementar tudo de uma vez.

A ideia é pegar um problema por vez e evoluir a aplicação. Por exemplo:

1. entender a cotação;
2. escrever testes;
3. melhorar o domínio;
4. adicionar segurança;
5. colocar Redis;
6. tornar processos assíncronos;
7. adicionar pagamentos;
8. lidar com falhas;
9. distribuir;
10. colocar Kubernetes/AWS.

O projeto deve ficar mais complexo porque os problemas ficaram mais complexos, e não apenas porque adicionamos tecnologias.
