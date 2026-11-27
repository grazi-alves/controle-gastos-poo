# Controle de Gastos - Trabalho Prático de Orientação por Objetos

## Descrição do Projeto

Desenvolvimento de uma aplicação de console em Java para controle financeiro pessoal. O programa registra receitas e despesas de uma conta, classifica cada transação em um plano de contas, mantém o saldo sempre atualizado e emite o extrato, utilizando os conceitos de orientação a objetos (classes e objetos, encapsulamento, herança simples, polimorfismo e exceções).

O enunciado do trabalho pode ser encontrado aqui:

- [Trabalho Prático - Controle de Gastos](https://github.com/andrelanna/fga0158/tree/master/trabalhoPratico#trabalho-pr%C3%A1tico-de-orienta%C3%A7%C3%A3o-por-objetos)

---
- **Disciplina:** Orientação por Objetos - FGA/UnB
- **Curso:** Engenharia de Software
- **Turma:** 26.2

# Dados do grupo


| Nome completo | GitHub |
|---------------|-----------|
| Graziele Alves| https://github.com/grazi-alves |
| Leonardo Prais | https://github.com/PRAIS2K |
| Pedro Miguel| https://github.com/PmGabeto |


## Como obter o projeto

Você pode obter o projeto de duas formas:

### 1. Usando Git

Se você tem o Git instalado, basta clonar o repositório com o comando:

```bash
git clone https://github.com/grazi-alves/controle-gastos-oo.git
cd controle-gastos-poo
```


### 2. Baixando o arquivo .zip

- Acesse o repositório no GitHub.
- Clique em **Code** > **Download ZIP**.
- Extraia o arquivo `.zip` em uma pasta de sua preferência.
---

## Requisitos

- Java **JDK 17 ou superior** (verifique com `java -version` e `javac -version`).
- Nenhuma biblioteca externa: o projeto usa somente a biblioteca padrão do Java.

---
## Instruções para Compilação e Execução

### 1. Compilação

Há duas formas para se compilar:

#### 1.1 Visual Studio Code (VS Code)

- Caso tenha o VS Code instalado, recomenda-se instalar a extensão **"Extension Pack for Java"** (ID: `vscjava.vscode-java-pack`) para facilitar a edição, compilação e execução de projetos Java.
  - Para instalar:
    1. Abra o VS Code
    2. Vá em **Extensões** (ícone de quadrados na barra lateral ou `Ctrl+Shift+X`)
    3. Pesquise por `Extension Pack for Java`
    4. Clique em **Instalar**
- Após instalar a extensão, você pode compilar o projeto diretamente pelo VS Code.

#### 1.2 Terminal

Se preferir compilar pelo terminal, siga os passos abaixo:

1. Abra o terminal na pasta raiz do projeto.
2. Compile todos os arquivos `.java` da pasta `src` para a pasta `bin`:


### Windows (PowerShell)

```powershell
javac -encoding UTF-8 -d bin (Get-ChildItem -Recurse -Filter *.java src).FullName
java -cp bin br.unb.fga.controlegastos.app.Main
```

### Windows (Prompt de Comando)

```bat
dir /s /b src\*.java > fontes.txt
javac -encoding UTF-8 -d bin @fontes.txt
java -cp bin br.unb.fga.controlegastos.app.Main
```

### Linux / macOS

```bash
javac -encoding UTF-8 -d bin $(find src -name "*.java")
java -cp bin br.unb.fga.controlegastos.app.Main
```

### Acentos no console do Windows

Se os acentos aparecerem como `?` ou `Ã§`, execute antes do `java`:

```powershell
chcp 65001
```

No JDK 19 ou superior, também é possível executar com:

```powershell
java -Dstdout.encoding=UTF-8 -cp bin br.unb.fga.controlegastos.app.Main
```
## Como usar

Ao iniciar, o programa mostra a tela inicial:

```
=== CONTROLE DE GASTOS ===
1 - Rodar roteiro de demonstração
2 - Usar o controle de gastos
0 - Sair
```

### 1 - Roteiro de demonstração

Executa automaticamente, com a conta de **Maria Souza**, todos os exemplos do enunciado:

- **4.1:** inserção das cinco transações e extrato;
- **4.2:** atualização da transação 3 (R$ 650,00 → R$ 700,00) e remoção da transação 4;
- **4.3:** as sete situações de exceção (E1 a E7), cada uma capturada, com a mensagem exibida;
- **conferência do saldo final:** esperado R$ 2.499,60.

Em seguida, executa os **casos complementares**: ordem de verificação das regras, valor zero e texto em branco, atualização de categoria e de nome/descrição, identificadores inexistentes ou repetidos, extratos por categoria e por período, leitura de valores no padrão brasileiro e coerção com `equals`.

Cada caso de erro compara a exceção obtida com a esperada e confere se a conta permaneceu inalterada. O resultado aparece como `(OK)`, ou como `FALHOU` / `CONTA ALTERADA` em caso de divergência.

Ao final, o programa pergunta se o usuário deseja usar o controle de gastos.

### 2 - Controle de gastos (menu interativo)

O programa pede o nome do titular e abre o menu:

```
1 - Adicionar receita
2 - Adicionar despesa
3 - Imprimir extrato
4 - Consultar saldo
5 - Atualizar transação   (valor, categoria ou nome e descrição)
6 - Remover transação
0 - Sair
```

- Valores são digitados no **padrão brasileiro**: `2400`, `2.400`, `2.400,00` ou `125,50`. Formatos ambíguos, como `2.4` ou `2,400`, são recusados.
- Na inserção e na atualização, só são listadas as categorias compatíveis com o tipo da transação (receita ou despesa).
- Qualquer operação recusada (saldo insuficiente, valor inválido, nome vazio, id inexistente...) exibe a mensagem do erro, e o programa continua, com a conta exatamente como estava.

---




## Estrutura do Projeto

```
.
├── README.md
└── src/
    └── br/unb/fga/controlegastos/
        ├── app/
        │   ├── Main.java                    # tela inicial e menu interativo
        │   └── RoteiroDemonstracao.java     # roteiro dos exemplos 4.1, 4.2 e 4.3 + casos complementares
        ├── modelo/
        │   ├── Transacao.java               # superclasse abstrata das transações
        │   ├── Receita.java                 # soma o valor ao saldo
        │   ├── Despesa.java                 # subtrai o valor do saldo
        │   ├── Categoria.java               # plano de contas (enum)
        │   ├── TipoTransacao.java           # RECEITA ou DESPESA (enum)
        │   ├── Conta.java                   # guarda as transações e mantém o saldo
        │   ├── Pessoa.java                  # titular da conta
        │   ├── OperacoesDeConta.java        # interface das operações da conta
        │   └── Imprimivel.java              # interface: linha do extrato e detalhamento
        ├── repositorio/
        │   ├── RepositorioTransacoes.java   # interface genérica <T extends Transacao>
        │   └── RepositorioEmMemoria.java    # implementação com lista em memória
        ├── excecoes/
        │   ├── ControleDeGastosException.java      # exceção-base do aplicativo
        │   ├── ValorInvalidoException.java
        │   ├── NomeInvalidoOuNuloException.java
        │   ├── CategoriaNaoDefinidaException.java
        │   ├── SaldoInsuficienteException.java
        │   ├── IdDesconhecidoException.java        # extra: id inexistente
        │   ├── TransacaoJaRegistradaException.java # extra: mesma transação inserida duas vezes
        │   └── DataInvalidaException.java          # extra: período de extrato inválido
        └── util/
            └── FormatadorMoeda.java         # formata e lê valores em reais (pt-BR)
```
## Principais Funcionalidades Implementadas

- Cadastro de transações do tipo receita e despesa
- Atualização de transações (valor, categoria, nome e descrição) e remoção
- Plano de contas com categorias de receita e de despesa (as mínimas do enunciado e outras)
- Saldo sempre atualizado e nunca negativo
- Extrato com o saldo acumulado após cada transação e o saldo final
- Extrato filtrado por categoria e por período
- Detalhamento de uma transação, com a descrição
- Leitura e exibição de valores no padrão brasileiro, com `BigDecimal`
- Exceções próprias: `ValorInvalidoException`, `NomeInvalidoOuNuloException`, `CategoriaNaoDefinidaException` e `SaldoInsuficienteException`, todas derivadas de `ControleDeGastosException`
- Ordem de verificação do enunciado: (1) nome e descrição, (2) categoria, (3) valor, (4) saldo
- Conta consistente após falha: operação recusada não altera saldo nem transações
- Roteiro de demonstração automático com verificação de esperado × obtido

---

## Conceitos de Orientação a Objetos Aplicados

| Conceito | Onde aparece |
|----------|--------------|
| Classes e objetos | `Transacao`, `Receita`, `Despesa`, `Conta`, `Pessoa`, `RepositorioEmMemoria`; objetos criados na `Main` e no `RoteiroDemonstracao` |
| Pacotes | `app`, `modelo`, `repositorio`, `excecoes`, `util` |
| Interfaces | `OperacoesDeConta`, `Imprimivel`, `RepositorioTransacoes<T>`; a `Main` declara as variáveis pelo tipo da interface |
| Modificadores de acesso | atributos `private`; construtores e `aplicarSinal()` de `Transacao` `protected`; `setValor`, `setCategoria` e `simularEfeito` de pacote (só a `Conta` altera valor e categoria) |
| Elementos estáticos | gerador de ids `proximoId`, formatador de datas, constantes da `Conta`, `FormatadorMoeda`, `Categoria.porTipo()` |
| Herança simples | `Transacao` → `Receita` / `Despesa` (com `super`); `ControleDeGastosException` → exceções do domínio |
| Polimorfismo de sobrescrita | `aplicarSinal()` em `Receita` e `Despesa`; `Categoria.toString()`; `equals` / `hashCode` |
| Polimorfismo de sobrecarga | `Conta.extrato()` (3 versões), `Conta.atualizar()` (3 versões), construtores de `Receita` e `Despesa` |
| Polimorfismo de coerção | `Transacao.equals(Object)`: `instanceof` e cast explícito para `Transacao` |
| Polimorfismo de inclusão | listas de `Transacao` com receitas e despesas; `Imprimivel linha = t` no extrato |
| Polimorfismo paramétrico | `RepositorioTransacoes<T extends Transacao>` e `RepositorioEmMemoria<T>` |
| Exceções | 4 exceções do enunciado + 3 extras; `throw` / `throws` no modelo e `try` / `catch` na `Main` e no roteiro |


---








## Contato

grazielealves.tech@gmail.com
pedromsgabeto@gmail.com
