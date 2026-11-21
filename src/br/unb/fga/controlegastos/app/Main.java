package br.unb.fga.controlegastos.app;
import java.math.BigDecimal;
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

        try (Scanner scanner = new Scanner(System.in)) {
            boolean executando = true;

            while (executando) {
                exibirMenu();
                String entrada = scanner.nextLine().trim();

                try {
                    int opcao = Integer.parseInt(entrada);
                    switch (opcao) {
                        case 1:
                            adicionarTransacao(scanner, transacoes, TipoTransacao.RECEITA);
                            break;
                        case 2:
                            adicionarTransacao(scanner, transacoes, TipoTransacao.DESPESA);
                            break;
                        case 3:
                            imprimirExtrato(transacoes);
                            break;
                        case 4:
                            System.out.println("Saldo atual: R$ " + calcularSaldo(transacoes).toPlainString());
                            break;
                        case 0:
                            executando = false;
                            System.out.println("Encerrando o Controle de Gastos.");
                            break;
                        default:
                            System.out.println("Opção inválida. Escolha uma opção do menu.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Digite o número de uma opção válida.");
                }
            }
        }
    }
    private static void exibirMenu() {
        System.out.println("\n=== CONTROLE DE GASTOS ===");
        System.out.println("1 - Adicionar receita");
        System.out.println("2 - Adicionar despesa");
        System.out.println("3 - Imprimir extrato");
        System.out.println("4 - Consultar saldo");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
    }

    private static void adicionarTransacao(Scanner scanner, List<Transacao> transacoes,
            TipoTransacao tipo) {
        String nome = lerTexto(scanner, "Nome: ");
        String descricao = lerTexto(scanner, "Descrição: ");

        System.out.print("Valor: R$ ");
        BigDecimal valor;
        try {
            valor = new BigDecimal(scanner.nextLine().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            System.out.println("Valor inválido. Digite um número, por exemplo: 125,50.");
            return;
        }

}
