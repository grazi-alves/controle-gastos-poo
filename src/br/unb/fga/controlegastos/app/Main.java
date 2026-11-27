package br.unb.fga.controlegastos.app;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

import br.unb.fga.controlegastos.excecoes.ControleDeGastosException;
import br.unb.fga.controlegastos.excecoes.NomeInvalidoOuNuloException;
import br.unb.fga.controlegastos.modelo.*;
import br.unb.fga.controlegastos.repositorio.RepositorioEmMemoria;
import br.unb.fga.controlegastos.repositorio.RepositorioTransacoes;
import br.unb.fga.controlegastos.util.FormatadorMoeda;

public class Main {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean escolheu = false;
            while (!escolheu) {
                System.out.println("=== CONTROLE DE GASTOS ===");
                System.out.println("1 - Rodar roteiro de demonstração");
                System.out.println("2 - Usar o controle de gastos");
                System.out.println("0 - Sair");
                System.out.print("Escolha: ");
                String modo = scanner.nextLine().trim();
                switch (modo) {
                    case "1":
                        new RoteiroDemonstracao().executar();
                        System.out.print("\nDeseja usar o controle de gastos agora? (s/n): ");
                        if (!scanner.nextLine().trim().equalsIgnoreCase("s")) {
                            System.out.println("Encerrando o Controle de Gastos.");
                            return;
                        }
                        escolheu = true;
                        break;
                    case "2":
                        escolheu = true;
                        break;
                    case "0":
                        System.out.println("Encerrando o Controle de Gastos.");
                        return;
                    default:
                        System.out.println("Opção inválida.\n");
                }
            }

            // A Main só cria os objetos; a regra de negócio fica na Conta.
            // Variáveis declaradas pelo tipo da INTERFACE (encapsulamento).
            Pessoa titular = null;
            while (titular == null) {
                System.out.print("Nome do titular: ");
                String nomeTitular = scanner.nextLine();
                try {
                    titular = new Pessoa(nomeTitular);
                } catch (NomeInvalidoOuNuloException e) {
                    System.out.println(e.getMessage());
                }
            }

            RepositorioTransacoes<Transacao> repositorio = new RepositorioEmMemoria<>();
            OperacoesDeConta conta = new Conta(titular, repositorio);


            while (true) {
                System.out.println("\n=== CONTROLE DE GASTOS - Titular: " + titular.getNome() + " ===");
                System.out.println("1 - Adicionar receita");
                System.out.println("2 - Adicionar despesa");
                System.out.println("3 - Imprimir extrato");
                System.out.println("4 - Consultar saldo");
                System.out.println("5 - Atualizar transação");
                System.out.println("6 - Remover transação");
                System.out.println("0 - Sair");
                System.out.print("Escolha: ");

                if (!scanner.hasNextLine()) {
                    break;
                }

                String opcao = scanner.nextLine().trim();
                switch (opcao) {
                    case "1":
                    case "2": {
                        TipoTransacao tipo = opcao.equals("1")
                                ? TipoTransacao.RECEITA : TipoTransacao.DESPESA;

                        System.out.print("Nome: ");
                        String nome = scanner.nextLine().trim();
                        System.out.print("Descrição: ");
                        String descricao = scanner.nextLine().trim();
                        System.out.print("Valor: R$ ");

                        BigDecimal valor;
                        try {
                            valor = FormatadorMoeda.paraValor(scanner.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Valor inválido. Digite um número, por exemplo: 2.400 ou 125,50.");
                            break;
                        }

                        List<Categoria> categorias = Categoria.porTipo(tipo);
                        System.out.println("Categorias:");
                        for (int i=0; i < categorias.size(); i++) {
                        System.out.println((i+1) + " - " + categorias.get(i).getNome());
                        }

                        System.out.print("Escolha a categoria: ");
                        int escolha;
                        try {
                            escolha = Integer.parseInt(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            System.out.println("Categoria inválida.");
                            break;
                        }
                        if (escolha < 1 || escolha > categorias.size()) {
                            System.out.println("Categoria inválida.");
                            break;
                        }

                        Categoria categoria = categorias.get(escolha - 1);
                        LocalDate data = LocalDate.now();
                        try {
                            Transacao transacao = tipo == TipoTransacao.RECEITA
                                    ? new Receita(nome, descricao, valor, data, categoria)
                                    : new Despesa(nome, descricao, valor, data, categoria);
                            conta.inserir(transacao);
                            System.out.println(tipo == TipoTransacao.RECEITA
                                    ? "Receita adicionada com sucesso."
                                    : "Despesa adicionada com sucesso.");
                        } catch (ControleDeGastosException e) {
                            System.out.println("Não foi possível adicionar a transação: " + e.getMessage());
                        }
                        break;
                    }
                    case "3":
                        System.out.println(conta.extrato());
                        break;
                    case "4":
                        System.out.println("Saldo atual: " + FormatadorMoeda.formatar(conta.getSaldo()));
                        break;
                    case "5": {
                        System.out.print("ID da transação: ");
                        int id;
                        try {
                            id = Integer.parseInt(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            System.out.println("ID inválido.");
                            break;
                        }
                        try {
                            System.out.println(conta.detalhar(id));   // mostra a descrição também

                            System.out.println("O que deseja atualizar?");
                            System.out.println("1 - Valor");
                            System.out.println("2 - Categoria");
                            System.out.println("3 - Nome e descrição");
                            System.out.print("Escolha: ");
                            String campo = scanner.nextLine().trim();

                            switch (campo) {
                                case "1": {
                                    System.out.print("Novo valor: R$ ");
                                    BigDecimal novoValor;
                                    try {
                                        novoValor = FormatadorMoeda.paraValor(scanner.nextLine());
                                    } catch (NumberFormatException e) {
                                        System.out.println("Valor inválido.");
                                        break;
                                    }
                                    conta.atualizar(id, novoValor);
                                    System.out.println("Valor atualizado.");
                                    break;
                                }
                                case "2": {
                                    // Só as categorias do mesmo tipo da transação (receita ou despesa)
                                    List<Categoria> permitidas = Categoria.porTipo(conta.tipoDe(id));
                                    for (int i = 0; i < permitidas.size(); i++) {
                                        System.out.println((i + 1) + " - " + permitidas.get(i).getNome());
                                    }
                                    System.out.print("Nova categoria: ");
                                    int escolha;
                                    try {
                                        escolha = Integer.parseInt(scanner.nextLine().trim());
                                    } catch (NumberFormatException e) {
                                        System.out.println("Categoria inválida.");
                                        break;
                                    }
                                    if (escolha < 1 || escolha > permitidas.size()) {
                                        System.out.println("Categoria inválida.");
                                        break;
                                    }
                                    conta.atualizar(id, permitidas.get(escolha - 1));
                                    System.out.println("Categoria atualizada.");
                                    break;
                                }
                                case "3": {
                                    System.out.print("Novo nome: ");
                                    String novoNome = scanner.nextLine().trim();
                                    System.out.print("Nova descrição: ");
                                    String novaDescricao = scanner.nextLine().trim();
                                    conta.atualizar(id, novoNome, novaDescricao);
                                    System.out.println("Nome e descrição atualizados.");
                                    break;
                                }
                                default:
                                    System.out.println("Opção inválida.");
                            }
                        } catch (ControleDeGastosException e) {
                            System.out.println("Não foi possível atualizar: " + e.getMessage());
                        }
                        break;
                    }
                    case "6": {
                        System.out.print("ID da transação: ");
                        int id;
                        try {
                            id = Integer.parseInt(scanner.nextLine().trim());
                        } catch (NumberFormatException e) {
                            System.out.println("ID inválido.");
                            break;
                        }
                        try {
                            conta.remover(id);
                            System.out.println("Transação " + id + " removida.");
                        } catch (ControleDeGastosException e) {
                            System.out.println("Não foi possível remover: " + e.getMessage());
                        }
                        break;
                    }
                    case "0":
                        System.out.println("Encerrando o Controle de Gastos.");
                        return;
                    default:
                        System.out.println("Opção inválida. Escolha uma opção do menu.");
                }
            }
        } catch (NoSuchElementException e) {
        // A entrada acabou no meio de uma pergunta (Ctrl+Z no Windows, Ctrl+D no Linux):
        // encerra com uma mensagem em vez de mostrar o erro do Java.
        System.out.println();
        System.out.println("Entrada encerrada. Saindo do Controle de Gastos.");
    }

}
}
