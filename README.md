# Sabor da Terra: Pedidos e Entregas

Sistema desktop (Java Swing) para controlar o cardápio, os clientes, os pedidos, os pagamentos, as entregas e o relatório de vendas do **Restaurante Sabor da Terra**.

Projeto Integrador de Programação Orientada a Objetos (Problema C), do curso de Análise e Desenvolvimento de Sistemas, IFMA Campus Grajaú, turma ADS 2026/02. Professor: Dr. Welington Galvão.

![Tela de novo pedido](docs/print-novo-pedido.png)

## Integrantes (Grupo C)

- Anderson
- Jhadylla
- Maria Guajajara

## O problema

O restaurante começou a vender por mensagem de celular e cresceu mais rápido que a organização: pedidos se perdiam, o cardápio mudava sem avisar a cozinha e os entregadores não sabiam o que levar. O sistema centraliza esse controle, do momento em que o cliente pede até a entrega, e mostra ao final do dia quanto se vendeu.

## Funcionalidades

- **Cardápio:** incluir, alterar, marcar como esgotado, repor e tirar de linha itens de prato, bebida, sobremesa e combo.
- **Clientes:** cadastro com endereço de entrega.
- **Pedidos:** vários itens com quantidades, cupom de desconto, taxa de entrega e total.
- **Pagamentos:** dinheiro (com troco), Pix (com desconto), cartão (parcelado) e vale-refeição (com limite e sem bebida alcoólica).
- **Entregas:** atribuição a entregador disponível (moto, bicicleta ou a pé, cada um com limite de distância e de pedidos) e acompanhamento do andamento.
- **Cancelamento:** permitido enquanto o pedido não saiu para entrega.
- **Relatório do dia:** total, quantidade de pedidos, ticket médio, valores por categoria e por forma de pagamento, com exportação CSV.
- **Erros tratados:** o usuário vê mensagens claras, nunca erros técnicos.
- **Persistência:** os dados são mantidos depois de fechar o sistema.

## Requisitos

- JDK 17 ou superior *(CONFIRMAR a versão usada pelo grupo)*
- Nenhuma biblioteca externa
- Sistema operacional com ambiente gráfico (Windows, Linux ou macOS)

## Como executar

1. Clone o repositório e entre na pasta:

```bash
git clone https://github.com/mariaguajajara-wq/sabor-da-terra-poo.git
cd sabor-da-terra-poo
```

2. Compile.

Linux ou macOS:

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
```

Windows (PowerShell):

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
```

3. Execute:

```bash
java -cp out saborterra.Main
```

Na primeira execução, o sistema cria a pasta `dados/` e carrega entregadores e cupons de exemplo. A partir daí, tudo o que for cadastrado fica salvo nos arquivos `.dat` dessa pasta. Para voltar ao estado inicial, feche o sistema e apague a pasta `dados/`.

## Roteiro de demonstração

1. Cadastrar itens de todas as categorias, incluindo um combo.
2. Criar pedidos e pagar de duas formas diferentes (por exemplo, dinheiro e Pix).
3. Mostrar a taxa de entrega com dois meios de transporte.
4. Tentar pedir bebida alcoólica para um cliente menor de idade e um item esgotado.
5. Cancelar um pedido a tempo e tentar cancelar outro que já saiu para entrega.
6. Fechar o sistema, abrir de novo e mostrar o histórico do cliente e o relatório.

## Estrutura do projeto

```
src/saborterra/
  Main.java        ponto de entrada
  dominio/         classes do problema (CardapioItem, Pedido, Pagamento, Cliente...)
  excecao/         exceções próprias (RegraNegocioException e subclasses, PersistenciaException)
  repositorio/     interface Repositorio e gravação em arquivo (serialização Java)
  servico/         regras de uso que ligam as telas ao domínio
  ui/              telas Swing (sem regra de negócio)
docs/              UML de classes e prints
dados/             arquivos .dat gerados na execução
```

## Os 10 itens do projeto

| # | Item | Onde está |
|---|------|-----------|
| 1 | Abstração | `CardapioItem`, `Pedido`, `Pagamento` |
| 2 | Encapsulamento | `Cliente`, `Entregador`, `Pedido.adicionarItem` (validação) |
| 3 | Associação | `Pedido`–`ItemPedido` (composição), `Cliente`–`Endereco`, `Combo`–`ItemCombo` |
| 4 | Herança | `CardapioItem` → `Prato`, `Bebida`, `Sobremesa`, `Combo`; `Pagamento` → 4 formas |
| 5 | Classes abstratas | `CardapioItem`, `Pagamento`, `RegraNegocioException`, `RepositorioArquivo` |
| 6 | Polimorfismo | `pagamento.valorCobrado(total())` e `item.getPreco()` em `Pedido` e `ItemPedido` |
| 7 | Interfaces | `Repositorio<T>` e `Identificavel` |
| 8 | Exceções | 7 de regra de negócio (verificadas) e `PersistenciaException`, tratadas em `TratadorErros` |
| 9 | Persistência | Serialização Java em `RepositorioArquivo` (um `.dat` por tipo de dado) |
| 10 | Interface gráfica | `TelaPrincipal`, `TelaCardapio`, `TelaNovoPedido`, `TelaAcompanhamento`, `TelaRelatorio` |

O detalhamento de cada item, com classe, arquivo e linha, está no documento de respostas entregue no Classroom.

## Diagrama UML

O diagrama de classes está em [`docs/`](docs/) *(CONFIRMAR o nome do arquivo do UML e ajustar o link, por exemplo `docs/uml.pdf`)*.

## Versão da entrega

Tag **v1.0**.
