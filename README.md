# Estoque API

API simples de **controle de estoque** feita em **Java com Spring Boot**, com banco de dados **MySQL**.

Autor: **Raisson Lúcio da Silva**

O sistema cadastra produtos e controla as **entradas e saídas** do estoque. Quando registra uma movimentação, a quantidade do produto é atualizada automaticamente — e ele não deixa sair mais do que tem em estoque.

## Tecnologias

- **Java 17**
- **Spring Boot** — cria a API REST
- **Spring Data JPA** — conversa com o banco de dados
- **MySQL** — banco `estoque_db`
- **Maven** — gerencia as dependências do projeto

## Estrutura do projeto

```
src/main/java/com/raisson/estoque
├── EstoqueApplication.java   # Classe principal, é ela que liga o sistema
├── controller/               # Endereços da API (produtos e movimentações)
├── model/                    # Classes Produto e Movimentacao (tabelas do banco)
└── repository/               # Acesso ao banco de dados
```

## Como rodar

1. Ligue o **MySQL** (pelo XAMPP ou pelo MySQL Workbench) e execute o arquivo `database/schema.sql` pra criar o banco `estoque_db` com alguns produtos de exemplo.
2. Configure o usuário e a senha do seu MySQL nas variáveis de ambiente `DB_USERNAME` e `DB_PASSWORD` (no IntelliJ: **Run > Edit Configurations > Environment variables**). Se não configurar, ele usa o usuário `root` sem senha.
3. Rode a classe `EstoqueApplication` pelo IntelliJ/VS Code, ou pelo terminal:

```bash
mvn spring-boot:run
```

A API sobe em `http://localhost:8080`.

## Endpoints

```
GET    /api/produtos                  Lista todos os produtos
GET    /api/produtos/{id}             Busca um produto pelo id
GET    /api/produtos/estoque-baixo    Produtos no estoque mínimo ou abaixo
POST   /api/produtos                  Cadastra um produto
PUT    /api/produtos/{id}             Atualiza um produto
DELETE /api/produtos/{id}             Exclui um produto

POST   /api/movimentacoes             Registra entrada ou saída
GET    /api/movimentacoes             Lista as movimentações
GET    /api/movimentacoes/produto/{id}  Histórico de um produto
```

## Exemplo: registrar uma saída

```json
{
  "produtoId": 2,
  "tipo": "SAIDA",
  "quantidade": 2,
  "observacao": "Venda"
}
```

Isso tira 2 unidades do produto 2 e salva a movimentação no histórico, com o saldo de antes e o de depois.
