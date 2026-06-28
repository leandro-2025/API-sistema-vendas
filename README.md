# Sistema de Vendas

API REST desenvolvida com **Spring Boot** para gerenciamento de vendas, clientes e produtos.

O sistema permite cadastrar produtos e clientes, realizar vendas com múltiplos itens, controlar automaticamente o estoque e consultar as vendas realizadas.

---

## Autor

Desenvolvido por **Leandro** durante os estudos de Java e Spring Boot.

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL
- Maven

---

## Funcionalidades

### Produtos
- Cadastro de produtos
- Listagem de produtos
- Consulta por ID
- Atualização de produtos
- Exclusão de produtos

### Clientes
- Cadastro de clientes
- Listagem de clientes
- Consulta por ID
- Atualização de clientes
- Exclusão de clientes

### Vendas
- Realização de vendas
- Associação de cliente à venda
- Venda com múltiplos produtos
- Cálculo automático do subtotal de cada item
- Cálculo automático do valor total da venda
- Baixa automática do estoque
- Consulta de vendas
- Consulta de venda por ID

---

## Estrutura do projeto

```
src
├── controller
├── dto
├── model
├── repository
└── service
```

O projeto segue a arquitetura em camadas utilizada no Spring Boot:

- **Controller** → recebe as requisições HTTP.
- **Service** → contém as regras de negócio.
- **Repository** → realiza o acesso ao banco de dados.
- **Model** → representa as entidades do sistema.
- **DTO** → utilizado para entrada e saída de dados da API.

---

## Relacionamentos

- Um cliente pode possuir várias vendas.
- Uma venda pertence a um cliente.
- Uma venda possui vários itens.
- Cada item pertence a uma venda.
- Cada item está associado a um produto.

---

## Principais regras de negócio

- Não permite venda de produto inexistente.
- Não permite venda com quantidade menor ou igual a zero.
- Não permite venda com estoque insuficiente.
- Atualiza automaticamente o estoque após cada venda.
- Calcula automaticamente o subtotal de cada item.
- Calcula automaticamente o valor total da venda.

---

## Endpoints

### Produtos

| Método | Endpoint |
|---------|----------|
| POST | `/produtos` |
| GET | `/produtos` |
| GET | `/produtos/{id}` |
| PUT | `/produtos/{id}` |
| DELETE | `/produtos/{id}` |

### Clientes

| Método | Endpoint |
|---------|----------|
| POST | `/clientes` |
| GET | `/clientes` |
| GET | `/clientes/{id}` |
| PUT | `/clientes/{id}` |
| DELETE | `/clientes/{id}` |

### Vendas

| Método | Endpoint |
|---------|----------|
| POST | `/vendas` |
| GET | `/vendas` |
| GET | `/vendas/{id}` |

---

## Exemplo de venda

```json
{
  "clienteId": 1,
  "itens": [
    {
      "produtoId": 1,
      "quantidade": 2
    },
    {
      "produtoId": 2,
      "quantidade": 1
    }
  ]
}
```

---

## Exemplo de resposta

```json
{
  "id": 1,
  "cliente": "Leandro",
  "dataHora": "2026-06-27T18:38:18",
  "valorTotal": 950.0,
  "itens": [
    {
      "produto": "Monitor Gamer",
      "quantidade": 2,
      "subTotal": 700.0
    },
    {
      "produto": "Mouse Gamer",
      "quantidade": 1,
      "subTotal": 250.0
    }
  ]
}
```

---

## Conceitos praticados

Durante o desenvolvimento deste projeto foram aplicados conceitos importantes do ecossistema Spring Boot:

- API REST
- Spring Boot
- Spring Data JPA
- DTOs de entrada e saída
- Conversão de entidades para ResponseDTO
- Relacionamentos OneToMany e ManyToOne
- Regras de negócio
- Organização em camadas
- Controle de estoque
- Persistência com MySQL

---

