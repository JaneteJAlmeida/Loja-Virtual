# 🛒 Loja Virtual — Arquitetura de Microsserviços

Sistema de e-commerce desenvolvido com Java 17 e Spring Boot, estruturado em microsserviços independentes com bancos de dados isolados, cálculo dinâmico de promoções por lote, tratamento padronizado de exceções, testes automatizados com cobertura validada pelo JaCoCo e orquestração completa via Docker Compose.

---

## 🏗️ Arquitetura e Serviços

A solução é dividida em dois microsserviços que se comunicam de forma síncrona via HTTP (`RestClient`):

| Serviço | Porta | Banco de Dados (Host) | Responsabilidade |
| :--- | :---: | :---: | :--- |
| **`catalogo-service`** | `8081` | PostgreSQL (`5433`) | Gerenciamento de produtos e consulta de regras de promoção. |
| **`carrinho-service`** | `8082` | PostgreSQL (`5434`) | Criação de carrinhos, gestão de itens e cálculo de subtotais/descontos. |

### Fluxo de Comunicação
1. O cliente cria um carrinho e adiciona itens no **`carrinho-service`**.
2. O **`carrinho-service`** consulta o **`catalogo-service`** (`GET /api/v1/produtos/{id}`) para validar a existência do produto, obter seu preço atual e verificar se há promoção vinculada.
3. A **`CalculadoraPromocao`** processa os lotes promocionais (ex.: *3 por R\$ 10,00* ou *Leve 3, Pague 2*) e retorna o carrinho atualizado com o valor total consolidado.

---

## 🛠️ Tecnologias Utilizadas

* **Linguagem & Framework:** Java 17, Spring Boot 3.5, Spring Web, Spring Data JPA, Spring Validation
* **Banco de Dados:** PostgreSQL (Produção/Docker) e H2 Database (Testes)
* **Documentação de API:** SpringDoc OpenAPI (Swagger UI)
* **Qualidade & Testes:** JUnit 5, Mockito, Spring MockMvc, MockRestServiceServer e JaCoCo
* **Infraestrutura:** Docker & Docker Compose (Multi-stage builds)
* **Produtividade:** Lombok

---

## 🚀 Como Executar o Projeto

### Pré-requisitos
* [Docker](https://docker.com) e Docker Compose instalados
* *(Opcional para execução local)* JDK 17+ e Maven

### 1. Subir toda a arquitetura via Docker Compose (Recomendado)
Na pasta raiz do projeto, execute:

```bash
docker compose up -d --build
```

Verifique se os 4 containers estão ativos (`catalogo-api`, `carrinho-api`, `catalogo-db` e `carrinho-db`):

```bash
docker ps
```

### 2. Executar localmente via IDE / Maven
Caso queira rodar as aplicações diretamente pelo IntelliJ ou terminal:

```bash
# 1. Suba apenas os bancos de dados
docker compose up -d postgres-catalogo postgres-carrinho

# 2. Inicie o catálogo (em um terminal)
cd catalogo-service
./mvnw spring-boot:run

# 3. Inicie o carrinho (em outro terminal)
cd carrinho-service
./mvnw spring-boot:run
```

---

## 📖 Documentação Interativa (Swagger UI)

Com os serviços em execução, acesse as interfaces interativas para testar os endpoints:

* **Catálogo Service:** [http://localhost:8081/swagger-ui/index.html](http://localhost:8081/swagger-ui/index.html)
* **Carrinho Service:** [http://localhost:8082/swagger-ui/index.html](http://localhost:8082/swagger-ui/index.html)

## 📮 Collection do Postman

Para testar rapidamente todos os endpoints sem precisar montar as requisições manualmente, importe o arquivo **`LojaVirtual.postman_collection.json`** (disponível na raiz deste repositório) diretamente no **Postman**:

1. Abra o **Postman** e clique em **Import**.
2. Selecione o arquivo `LojaVirtual.postman_collection.json`.
3. Execute as requisições das pastas **Catálogo** (`8081`) e **Carrinho** (`8082`).

---

## 📌 Principais Endpoints

### Catálogo (`http://localhost:8081`)
* `GET /api/v1/promocoes` — Lista todas as promoções disponíveis.
* `POST /api/v1/produtos` — Cadastra um novo produto (com promoção opcional).
* `GET /api/v1/produtos` — Lista todos os produtos cadastrados.
* `GET /api/v1/produtos/{id}` — Busca detalhes de um produto por ID.
* `PUT /api/v1/produtos/{id}` — Atualiza dados e/ou promoção de um produto.
* `DELETE /api/v1/produtos/{id}` — Remove um produto do catálogo.

### Carrinho (`http://localhost:8082`)
* `POST /` — Cria um novo carrinho vazio.
* `GET /{id}` — Consulta os itens e o total atualizado do carrinho.
* `POST /{id}/itens` — Adiciona um produto (ou soma a quantidade) e recalcula promoções.
* `PATCH /{id}/itens/{produtoId}` — Altera a quantidade de um item específico.
* `DELETE /{id}/itens/{produtoId}` — Remove um item do carrinho.

---

## 🧪 Testes Automatizados e Cobertura

O projeto conta com suítes de testes unitários e de integração cobrindo controllers, serviços, regras de domínio, tratamento global de exceções e clientes HTTP, com verificação de cobertura configurada via **JaCoCo**.

Para executar os testes e gerar o relatório de cobertura:

```bash
cd catalogo-service
./mvnw verify

cd carrinho-service
./mvnw verify
```

Os relatórios HTML detalhados são gerados em `target/site/jacoco/index.html` dentro de cada microsserviço.

---

## 📂 Estrutura de Pastas

```text
Loja Virtual/
├── compose.yaml               # Orquestração dos containers (APIs + Bancos)
├── README.md                  # Documentação do projeto
├── catalogo-service/          # Microsserviço de Catálogo e Promoções
│   ├── Dockerfile
│   ├── pom.xml
│   └── src/
└── carrinho-service/          # Microsserviço de Carrinho e Cálculo
    ├── Dockerfile
    ├── pom.xml
    └── src/