# Roteiro de testes — Controle de Gastos (Grupo 7)


## Casos do enunciado (seções 4.1 a 4.3)

### 1. Inserção das cinco transações (seção 4.1)

| Caso | Entrada | Esperado | Obtido | Res. |
|---|---|---|---|---|
| T1 | Receita: Empresa Alfa Ltda., Salários, R$ 3.500,00 | ID 1; saldo R$ 3.500,00 | ID 1; saldo R$ 3.500,00 | ✅ |
| T2 | Despesa: Companhia de Energia, Luz, R$ 180,50 | ID 2; saldo R$ 3.319,50 | ID 2; saldo R$ 3.319,50 | ✅ |
| T3 | Despesa: Supermercado Bom Preço, Alimentação, R$ 650,00 | ID 3; saldo R$ 2.669,50 | ID 3; saldo R$ 2.669,50 | ✅ |
| T4 | Receita: João Silva (cliente), Honorários, R$ 800,00 | ID 4; saldo R$ 3.469,50 | ID 4; saldo R$ 3.469,50 | ✅ |
| T5 | Despesa: Operadora Conecta, Comunicações, R$ 119,90 | ID 5; saldo R$ 3.349,60 | ID 5; saldo R$ 3.349,60 | ✅ |
| T6 | Imprimir o extrato | 5 linhas com saldo acumulado; saldo final R$ 3.349,60 | 5 linhas com saldo acumulado; saldo final R$ 3.349,60 | ✅ |


### 2. Atualização e remoção (seção 4.2)

| Caso | Entrada | Esperado | Obtido | Res. |
|---|---|---|---|---|
| T7 | Atualizar a transação 3 de R$ 650,00 para R$ 700,00 | saldo R$ 3.299,60 | saldo R$ 3.299,60 | ✅ |
| T8 | Remover a transação 4 (receita de R$ 800,00) | saldo R$ 2.499,60 | saldo R$ 2.499,60 | ✅ |
| T9 | Imprimir o extrato | IDs 1, 2, 3 e 5 (o 4 não é renumerado); saldo final R$ 2.499,60 | IDs 1, 2, 3 e 5; saldo final R$ 2.499,60 | ✅ |


### 3. Situações de exceção (seção 4.3) — partindo do saldo R$ 2.499,60

| Caso | Entrada | Exceção esperada | Obtido | Res. |
|---|---|---|---|---|
| E1 | Inserir despesa de R$ 5.000,00 (Concessionária Veloz, Transporte) | `SaldoInsuficienteException` | exceção lançada; saldo R$ 2.499,60 inalterado | ✅ |
| E2 | Inserir despesa de R$ -50,00 (Padaria Pão Quente, Alimentação) | `ValorInvalidoException` | exceção lançada; saldo R$ 2.499,60 inalterado | ✅ |
| E3 | Inserir despesa com nome `""` e descrição "Compra" (Alimentação, R$ 20,00) | `NomeInvalidoOuNuloException` | exceção lançada; saldo R$ 2.499,60 inalterado | ✅ |
| E4 | Inserir despesa "Farmácia Vida" de R$ 40,00 sem categoria | `CategoriaNaoDefinidaException` | exceção lançada; saldo R$ 2.499,60 inalterado | ✅ |
| E5 | Inserir receita com categoria Luz (categoria de despesa) | `CategoriaNaoDefinidaException` | exceção lançada; saldo R$ 2.499,60 inalterado | ✅ |
| E6 | Remover a transação 1 (receita de R$ 3.500,00); o saldo iria a -R$ 1.000,40 | `SaldoInsuficienteException` | exceção lançada; saldo R$ 2.499,60 inalterado; transação 1 mantida | ✅ |
| E7 | Atualizar a transação 2 (R$ 180,50) para R$ 9.000,00 | `SaldoInsuficienteException` | exceção lançada; saldo R$ 2.499,60 inalterado; transação 2 mantém R$ 180,50 | ✅ |
| T10 | Conferir o saldo final | R$ 2.499,60 | R$ 2.499,60 | ✅ |


## Casos complementares

Regras que E1 a E7 não cobrem e recursos implementados além do mínimo.

### 4. C1 — Ordem de verificação: (1) nome/descrição → (2) categoria → (3) valor → (4) saldo

| Caso | Entrada (vários erros ao mesmo tempo) | Exceção esperada | Obtido | Res. |
|---|---|---|---|---|
| C1.1 | Nome vazio + sem categoria + valor negativo | `NomeInvalidoOuNuloException` (regra 1) | exceção esperada; conta inalterada | ✅ |
| C1.2 | Descrição vazia + sem categoria | `NomeInvalidoOuNuloException` (regra 1) | exceção esperada; conta inalterada | ✅ |
| C1.3 | Sem categoria + valor negativo | `CategoriaNaoDefinidaException` (regra 2) | exceção esperada; conta inalterada | ✅ |
| C1.4 | Receita com categoria de despesa (Moradia) + valor zero | `CategoriaNaoDefinidaException` (regra 2) | exceção esperada; conta inalterada | ✅ |
| C1.5 | Valor negativo maior que o saldo | `ValorInvalidoException` (regra 3) | exceção esperada; conta inalterada | ✅ |
| C1.6 | Tudo válido, valor R$ 99.999,00 (Loja Centro) | `SaldoInsuficienteException` (regra 4) | exceção esperada; conta inalterada | ✅ |


### 5. C2 — Decisões explícitas do enunciado (zero e texto em branco)

| Caso | Entrada | Exceção esperada | Obtido | Res. |
|---|---|---|---|---|
| C2.1 | Despesa de R$ 0,00 | `ValorInvalidoException` | exceção esperada; conta inalterada | ✅ |
| C2.2 | Nome só com espaços `"   "` | `NomeInvalidoOuNuloException` | exceção esperada; conta inalterada | ✅ |
| C2.3 | Descrição nula | `NomeInvalidoOuNuloException` | exceção esperada; conta inalterada | ✅ |


### 6. C3 — Atualização de categoria e de nome/descrição (sobrecarga de `atualizar`)

| Caso | Entrada | Esperado | Obtido | Res. |
|---|---|---|---|---|
| C3.1 | Trocar a categoria da transação 3 de Alimentação para Supermercado | categoria alterada; saldo R$ 2.499,60 sem mudança | categoria Supermercado; saldo R$ 2.499,60 | ✅ |
| C3.2 | Trocar nome e descrição da transação 3 | nome e descrição alterados | "Bom Preço Supermercados" / "Compras do mês de outubro" | ✅ |
| C3.3 | Trocar a categoria da despesa 3 para Salários (receita) | `CategoriaNaoDefinidaException` | exceção esperada; conta inalterada | ✅ |
| C3.4 | Atualizar o valor da transação 3 para R$ 0,00 | `ValorInvalidoException` | exceção esperada; conta inalterada | ✅ |
| C3.5 | Trocar nome (válido) e descrição (vazia) da transação 3 | `NomeInvalidoOuNuloException`; o nome também não muda | exceção lançada; nome e descrição continuam os anteriores | ✅ |


### 7. C4 — Identificadores

| Caso | Entrada | Esperado | Obtido | Res. |
|---|---|---|---|---|
| C4.1 | Remover a transação 99 (não existe) | `IdDesconhecidoException` | exceção esperada; conta inalterada | ✅ |
| C4.2 | Atualizar o valor da transação 99 (não existe) | `IdDesconhecidoException` | exceção esperada; conta inalterada | ✅ |
| C4.3 | Inserir de novo a transação 1 (o mesmo objeto) | `TransacaoJaRegistradaException` | exceção esperada; conta inalterada | ✅ |
| C4.4 | Inserir nova despesa (Padaria Pão Quente, Alimentação, R$ 15,00) | novo ID, sem reaproveitar o 4; saldo R$ 2.484,60 | ID 8 (os IDs 6 e 7 foram gastos por E1 e C1.6, recusadas por saldo); saldo R$ 2.484,60 | ✅ |


### 8. C5 — Extratos filtrados (sobrecarga de `extrato`)

| Caso | Entrada | Esperado | Obtido | Res. |
|---|---|---|---|---|
| C5.1 | `extrato(Categoria.LUZ)` | só a transação 2 | só a transação 2; saldo final R$ 2.484,60 | ✅ |
| C5.2 | `extrato(Categoria.LAZER)`, sem transações | extrato vazio | "Ainda não há transações para exibir." | ✅ |
| C5.3 | `extrato(01/10/2026, 10/10/2026)` | transações do período | transações 1, 2 e 3 | ✅ |
| C5.4 | `extrato(31/10/2026, 01/10/2026)` (período invertido) | `DataInvalidaException` | exceção esperada; conta inalterada | ✅ |


### 9. C6 — Leitura de valores no padrão brasileiro (`FormatadorMoeda.paraValor`)

| Caso | Entrada | Esperado | Obtido | Res. |
|---|---|---|---|---|
| C6.1 | `"2400"` | R$ 2.400,00 | R$ 2.400,00 | ✅ |
| C6.2 | `"2.400"` | R$ 2.400,00 | R$ 2.400,00 | ✅ |
| C6.3 | `"2.400,00"` | R$ 2.400,00 | R$ 2.400,00 | ✅ |
| C6.4 | `"180,50"` | R$ 180,50 | R$ 180,50 | ✅ |
| C6.5 | `"1.234.567,89"` | R$ 1.234.567,89 | R$ 1.234.567,89 | ✅ |
| C6.6 | `"-50"` | -R$ 50,00 (recusado depois pela transação) | -R$ 50,00 | ✅ |
| C6.7 | `"2.4"` | recusado | recusado (fora do padrão brasileiro) | ✅ |
| C6.8 | `"2,400"` | recusado | recusado (fora do padrão brasileiro) | ✅ |
| C6.9 | `"abc"` | recusado | recusado (fora do padrão brasileiro) | ✅ |


### 10. C7 — Polimorfismo de coerção: `equals(Object)` com `instanceof` e cast

| Caso | Entrada | Esperado | Obtido | Res. |
|---|---|---|---|---|
| C7.1 | `t1.equals(t1)` | `true` | `true` | ✅ |
| C7.2 | `t1.equals(t2)` | `false` (IDs diferentes) | `false` | ✅ |
| C7.3 | `t2.equals(objeto declarado como Object)` | `true` (Object convertido para Transacao) | `true` | ✅ |
| C7.4 | `t1.equals("texto")` | `false` (`instanceof` falha) | `false` | ✅ |


## Resumo

| Grupo | Casos | Resultado |
|---|---|---|
| Seções 4.1 a 4.3 do enunciado (T1–T10, E1–E7) | 17 | 17 ✅ |
| Casos complementares (C1–C7) | 35 | 35 ✅ |
| **Total** | **52** | **52 ✅** |

**Estado final da conta após todos os casos:** IDs 1, 2, 3, 5 e 8 — saldo final R$ 2.484,60.

Antes dos casos complementares, o saldo final é **R$ 2.499,60**, como pede o enunciado.
