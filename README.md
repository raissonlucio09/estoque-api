# Estoque API

Uma API REST para controlar produtos e movimentações de estoque. O projeto foi feito com Spring Boot e MySQL e mantém o saldo dos produtos atualizado quando uma entrada ou saída é registrada.

## O que a API faz

Com ela, é possível cadastrar e editar produtos, consultar o estoque atual, remover produtos e acompanhar o histórico de movimentações. O sistema também impede saídas maiores que o saldo disponível e lista os produtos que chegaram ao estoque mínimo.

A aplicação está organizada em camadas: os controllers recebem as requisições, os services concentram as regras de negócio, os repositories acessam o banco e os models representam as entidades persistidas.

## Tecnologias

| Tecnologia | Uso |
| --- | --- |
| Java 17 | Linguagem do projeto |
| Spring Boot | Estrutura da aplicação e API REST |
| Spring Data JPA | Persistência e consultas ao banco |
| MySQL | Banco de dados |
| Maven | Gerenciamento e execução do projeto |
| Bean Validation | Validação dos dados recebidos |

## Como executar

### 1. Pré-requisitos

Você precisa ter Java 17, Maven e MySQL instalados. O projeto usa o banco `estoque_db`.

### 2. Criar o banco

Execute o arquivo [`database/schema.sql`](database/schema.sql) no MySQL. Ele cria as tabelas e insere alguns produtos e movimentações de exemplo.

### 3. Configurar a conexão

A aplicação lê o usuário e a senha pelas variáveis `DB_USERNAME` e `DB_PASSWORD`. Se elas não forem definidas, o usuário padrão será `root` e a senha ficará vazia.

No Linux ou macOS, configure as variáveis antes de iniciar:

```bash
export DB_USERNAME=root
export DB_PASSWORD='sua_senha_do_mysql'
```

No IntelliJ, essas mesmas variáveis podem ser informadas em **Run > Edit Configurations > Environment variables**.

### 4. Iniciar a aplicação

Na pasta que contém o `pom.xml`, execute:

```bash
mvn spring-boot:run
```

A API ficará disponível em `http://localhost:8080`.

## Endpoints

| Método | Rota | Descrição |
| --- | --- | --- |
| `GET` | `/api/produtos` | Lista os produtos cadastrados |
| `GET` | `/api/produtos/{id}` | Busca um produto pelo ID |
| `GET` | `/api/produtos/estoque-baixo` | Lista produtos no estoque mínimo ou abaixo dele |
| `POST` | `/api/produtos` | Cadastra um produto |
| `PUT` | `/api/produtos/{id}` | Atualiza os dados de um produto |
| `DELETE` | `/api/produtos/{id}` | Remove um produto |
| `POST` | `/api/movimentacoes` | Registra uma entrada ou saída |
| `GET` | `/api/movimentacoes` | Lista todas as movimentações |
| `GET` | `/api/movimentacoes/produto/{id}` | Mostra o histórico de um produto |

## Exemplos de requisição

### Cadastrar um produto

```http
POST /api/produtos
Content-Type: application/json
```

```json
{
  "codigo": "PRD005",
  "nome": "Webcam Full HD",
  "descricao": "Webcam USB com microfone integrado",
  "categoria": "Periféricos",
  "quantidade": 10,
  "estoqueMinimo": 3,
  "precoUnitario": 149.90
}
```

### Registrar uma entrada ou saída

```http
POST /api/movimentacoes
Content-Type: application/json
```

```json
{
  "produtoId": 2,
  "tipo": "SAIDA",
  "quantidade": 2,
  "observacao": "Venda no balcão"
}
```

Uma `SAIDA` que ultrapasse o saldo disponível é recusada e não altera o estoque. Quando o saldo fica no estoque mínimo ou abaixo dele, a resposta informa o alerta correspondente.

## Estrutura do projeto

```text
src/main/java/com/raisson/estoque
├── controller    # Rotas da API
├── service       # Regras de negócio
├── repository    # Acesso ao banco com Spring Data JPA
├── model         # Entidades e enumerações
├── dto           # Objetos de entrada e resposta
└── exception     # Exceções e tratamento global de erros
```

## Próximas melhorias

Algumas evoluções naturais para o projeto são adicionar autenticação com Spring Security e JWT, criar testes automatizados, incluir paginação nas listagens e disponibilizar relatórios de estoque e consumo.

## Licença

Este projeto ainda não possui uma licença definida.
