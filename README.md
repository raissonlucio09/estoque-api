# Estoque API

API para cadastro de produtos e controle de entradas e saídas do estoque.

## Tecnologias

- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Maven

## Como rodar

1. Crie o banco executando o arquivo `database/schema.sql` no MySQL.
2. Configure o acesso ao banco no IntelliJ, em **Run > Edit Configurations > Environment variables**:

```text
DB_USERNAME=root;DB_PASSWORD=sua_senha_do_mysql
```

3. Confira se o arquivo `src/main/resources/application.properties` está assim:

```properties
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD:}
```

4. Rode a classe `EstoqueApplication` pelo IntelliJ ou execute:

```bash
mvn spring-boot:run
```

A aplicação inicia na porta `8080`.

## Endpoints

```text
GET    /api/produtos
GET    /api/produtos/{id}
GET    /api/produtos/estoque-baixo
POST   /api/produtos
PUT    /api/produtos/{id}
DELETE /api/produtos/{id}

POST   /api/movimentacoes
GET    /api/movimentacoes
GET    /api/movimentacoes/produto/{id}
```

## Exemplo de movimentação

```json
{
  "produtoId": 2,
  "tipo": "SAIDA",
  "quantidade": 2,
  "observacao": "Venda"
}
```

O saldo do produto é atualizado automaticamente. O sistema também impede uma saída maior que a quantidade disponível e mostra os produtos que estão no estoque mínimo.

## Estrutura

```text
src/main/java/com/raisson/estoque
├── controller
├── service
├── repository
├── model
├── dto
└── exception
```

Projeto desenvolvido para estudo de Spring Boot e criação de API REST.
