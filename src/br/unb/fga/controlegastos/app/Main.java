package br.unb.fga.controlegastos.app;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import br.unb.fga.controlegastos.excecoes.ControleDeGastosException;
import br.unb.fga.controlegastos.modelo.Categoria;
import br.unb.fga.controlegastos.modelo.Despesa;
import br.unb.fga.controlegastos.modelo.Receita;
import br.unb.fga.controlegastos.modelo.TipoTransacao;
import br.unb.fga.controlegastos.modelo.Transacao;

public class Main {

    public static void main(String[] args) {
        List<Transacao> transacoes = new ArrayList<>();
        BigDecimal saldo = BigDecimal.ZERO;

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== CONTROLE DE GASTOS ===");
                System.out.println("1 - Adicionar receita");
                System.out.println("2 - Adicionar despesa");
                System.out.println("3 - Imprimir extrato");
                System.out.println("4 - Consultar saldo");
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
                            valor = new BigDecimal(scanner.nextLine().trim().replace(',', '.'));
                        } catch (NumberFormatException e) {
                            System.out.println("Valor inválido. Digite um número, por exemplo: 125,50.");
                            break;
                        }

                        List<Categoria> categorias = new ArrayList<>();
                        System.out.println("Categorias:");
                        for (Categoria categoria : Categoria.values()) {
                            if (categoria.getTipo() == tipo) {
                                categorias.add(categoria);
                                System.out.println(categorias.size() + " - " + categoria.getNome());
                            }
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
                            transacoes.add(transacao);
                            saldo = saldo.add(transacao.efeitoNoSaldo());
                            System.out.println(tipo == TipoTransacao.RECEITA
                                    ? "Receita adicionada com sucesso."
                                    : "Despesa adicionada com sucesso.");
                        } catch (ControleDeGastosException e) {
                            System.out.println("Não foi possível adicionar a transação: " + e.getMessage());
                        }
                        break;
                    }
                    case "3": {
                        if (transacoes.isEmpty()) {
                            System.out.println("Ainda não há transações para exibir.");
                            break;
                        }
                        System.out.println(" ID  TIPO     NOME                      CATEGORIA       VALOR      SALDO");
                        BigDecimal saldoAcumulado = BigDecimal.ZERO;
                        for (Transacao transacao : transacoes) {
                            saldoAcumulado = saldoAcumulado.add(transacao.efeitoNoSaldo());
                            System.out.println(transacao.linhaDeExtrato(saldoAcumulado));
                        }
                        System.out.println("Saldo final: R$ " + saldo.toPlainString());
                        break;
                    }
                    case "4":
                        System.out.println("Saldo atual: R$ " + saldo.toPlainString());
                        break;
                    case "0":
                        System.out.println("Encerrando o Controle de Gastos.");
                        return;
                    default:
                        System.out.println("Opção inválida. Escolha uma opção do menu.");
                }
            }
        }
    }
}
