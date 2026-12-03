# Sistema de Gestão de Hotel

Aplicação de console em Java que gerencia o ciclo completo de uma hospedagem: cadastro de clientes, reserva, check-in, lançamento de consumo, check-out e faturamento.

> Projeto exigido pela disciplina de **Programação Orientada a Objetos** da **Universidade Federal Fluminense (UFF)**, sob orientação do professor **Carlos Alberto Soares Ribeiro**.

## Funcionalidades

- Cadastro, consulta, edição e remoção de clientes, acomodações e produtos
- Motor de reserva por período, com filtros por tipo e número de hóspedes
- Reserva, cancelamento, check-in e check-out
- Lançamento de consumo com preço congelado no momento da compra
- Geração de fatura
- Listagens de reservas por período, hóspedes atuais, consumos e histórico de faturas

## Tecnologias

- Java 17 ou 21
- Maven
- JDBC com SQLite, para salvar os objetos em disco
- JUnit, para testes automatizados
- Git, para versionamento

## Como executar

Pré-requisitos: JDK 17 ou superior e Maven.

Na pasta raiz do projeto (onde está o `pom.xml`):

```bash
mvn compile exec:java -Dexec.mainClass="org.YagoSantos.projeto.Main"
```

Pela IDE (por exemplo, IntelliJ IDEA), abra o projeto e execute a classe `Main`.

Para rodar os testes:

```bash
mvn test
```

## Arquitetura

O código é organizado em camadas, com o acesso a dados feito pelo padrão **DAO** (Data Access Object):

```
Main (console)
        ↓
service (regras de negócio)
        ↓
dao (interfaces) → dao/Impl (implementações)
        ↓
JDBC + SQLite
```

Há interfaces DAO e implementações para acomodações, clientes, consumos, faturas, hospedagens e produtos, além de uma base genérica (`DaoGenerico` e `DaoGenericoImpl`).

### Estrutura de pacotes

```
src/
├── main/
│   ├── java/org/YagoSantos/projeto/
│   │   ├── annotation/
│   │   ├── dao/            interfaces DAO
│   │   │   └── Impl/       implementações
│   │   ├── enums/
│   │   ├── exception/
│   │   ├── model/
│   │   ├── service/
│   │   ├── util/
│   │   ├── Main.java       ponto de entrada
│   │   ├── PrincipalAcomodacoes.java
│   │   ├── PrincipalCliente.java
│   │   ├── PrincipalConsumo.java
│   │   ├── PrincipalFatura.java
│   │   ├── PrincipalHospedagem.java
│   │   └── PrincipalProduto.java
│   └── resources/
└── test/
```

## Modelo de domínio

| Relacionamento | Cardinalidade |
|---|---|
| Cliente → Hospedagem | 1 para 0..* |
| Acomodação → Hospedagem | 1 para 0..* |
| Hospedagem → Consumo | 1 para 0..* |
| Produto → Consumo | 1 para 0..* |
| Hospedagem → Fatura | 1 para 0..1 |

## Ciclo da hospedagem

```mermaid
stateDiagram-v2
    [*] --> RESERVADA: reservar
    RESERVADA --> EM_ANDAMENTO: check-in
    RESERVADA --> CANCELADA: cancelar
    EM_ANDAMENTO --> EM_ANDAMENTO: lançar consumo
    EM_ANDAMENTO --> FINALIZADA: check-out
```

## Principais regras de negócio

- O CPF deve ser válido e único no sistema.
- A saída prevista deve ser posterior à entrada, e a entrada não pode estar no passado.
- Não há reservas sobrepostas para a mesma acomodação.
- Acomodações em manutenção não são oferecidas.
- Consumo só pode ser lançado em hospedagem em andamento.
- Mudanças no preço de um produto não alteram consumos já lançados.
- Clientes, acomodações e produtos com registros associados não podem ser removidos.

## Cálculo do custo total

```
Custo Total = (Diárias × Preço da Diária) + Σ (Quantidade × Preço Unitário do Consumo)
```

O número de diárias corresponde às noites entre a entrada real e a saída real, com mínimo de 1.

**Exemplo:** 3 diárias de R$ 200,00, 2 águas de R$ 6,00 e 1 jantar de R$ 80,00 totalizam **R$ 692,00**.
