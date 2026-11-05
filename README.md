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
git clone https://github.com/SEU-USUARIO/controle-gastos-oo.git
```

Depois, abra a pasta do projeto no Visual Studio Code.

### 2. Baixando o arquivo .zip

- Acesse o repositório no GitHub.
- Clique em **Code** > **Download ZIP**.
- Extraia o arquivo `.zip` em uma pasta de sua preferência.
- Abra a pasta extraída no Visual Studio Code, caso tenha o editor instalado.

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

   **Linux / macOS**

   ```bash
   mkdir -p bin
   javac -d bin $(find src -name "*.java")
   ```

   **Windows (Prompt de Comando)**

   ```bat
   mkdir bin
   dir /s /b src\*.java > fontes.txt
   javac -d bin @fontes.txt
   ```

### 2. Execução

#### 2.1 Visual Studio Code (VS Code)

- Caso tenha optado pelo VS Code:
  1. Abra o arquivo `Main.java`
  2. Clique no botão de play ▶️ no canto superior direito para executar o programa.

#### 2.2 Terminal

- Caso tenha optado pelo terminal, após a compilação execute o programa principal com:

```bash
java -cp bin controlegastos.app.Main
```

### 3. Observações

- É necessário ter o Java instalado (JDK 17 ou superior).
- O projeto usa somente a biblioteca padrão do Java, sem frameworks nem bibliotecas externas.
- As principais pastas do projeto são `src` (código-fonte) e `docs` (diagrama UML e relatório).

---

## Estrutura do Projeto

```
.
├── README.md
├── docs/        # diagrama de classes (UML) e relatório
├── media/       # vídeo de demonstração e prints da execução
└── src/
    └── controlegastos/
        ├── modelo/     # Transacao, Receita, Despesa, Categoria, Conta, Titular
        ├── excecoes/   # ControleGastosException e as exceções do domínio
        ├── servico/    # interfaces e classes genéricas
        └── app/        # Main com o roteiro de demonstração
```

---

## Vídeo de Demonstração

- O vídeo de demonstração está disponível na pasta `media` do projeto.
- Para assistir, abra o arquivo `media/video.mp4` com seu player de vídeo favorito.

---

## Prints da Execução

1. Inserção de transações e extrato:\
   [Print 1](media/print1.png)
2. Atualização e remoção de transações:\
   [Print 2](media/print2.png)
3. Tratamento das exceções:\
   [Print 3](media/print3.png)

---

## Principais Funcionalidades Implementadas

<!-- Ajustar esta lista ao final do projeto, mantendo só o que foi realmente implementado. -->

- Cadastro de transações do tipo receita e despesa
- Atualização e remoção de transações existentes
- Plano de contas com categorias de receita e de despesa
- Consulta do saldo atual, sempre atualizado após cada operação
- Extrato com saldo acumulado após cada transação e saldo final
- Exceções próprias: `ValorInvalidoException`, `NomeInvalidoOuNuloException`, `CategoriaNaoDefinidaException` e `SaldoInsuficienteException`
- Conta consistente após falha: operação recusada não altera saldo nem transações
- Uso de herança, polimorfismo (sobrescrita, sobrecarga, coerção, inclusão e paramétrico) e encapsulamento

---

## Conceitos de Orientação a Objetos Aplicados

<!-- Preencher ao final, com a classe e o método onde cada conceito aparece. -->

| Conceito | Onde aparece | Justificativa |
|----------|--------------|---------------|
| Classes e objetos | [preencher] | [preencher] |
| Encapsulamento (pacotes, interfaces, modificadores) | [preencher] | [preencher] |
| Herança simples | [preencher] | [preencher] |
| Polimorfismo (5 tipos) | [preencher] | [preencher] |
| Exceções | [preencher] | [preencher] |

---


## Contato

grazielealves.tech@gmail.com
