package br.unb.fga.controlegastos.app;

import java.time.LocalDate;

import br.unb.fga.controlegastos.excecoes.ControleDeGastosException;
import br.unb.fga.controlegastos.modelo.Categoria;
import br.unb.fga.controlegastos.modelo.Conta;
import br.unb.fga.controlegastos.modelo.Despesa;
import br.unb.fga.controlegastos.modelo.OperacoesDeConta;
import br.unb.fga.controlegastos.modelo.Pessoa;
import br.unb.fga.controlegastos.modelo.Receita;
import br.unb.fga.controlegastos.modelo.Transacao;
import br.unb.fga.controlegastos.repositorio.RepositorioEmMemoria;
import br.unb.fga.controlegastos.util.FormatadorMoeda;

/**
 * Roteiro de demonstração (seção 6 do enunciado).
 *
 * Parte 1: reproduz fielmente os exemplos das seções 4.1, 4.2 e 4.3
 *          e confere o saldo final esperado (R$ 2.499,60).
 * Parte 2: casos complementares, que mostram regras do enunciado não cobertas
 *          por E1 a E7 e os recursos que o grupo implementou a mais.
 *
 * Assim como a Main, o roteiro só cria objetos e envia mensagens a eles:
 * todas as regras (saldo, validações, ordem de verificação) ficam no modelo.
 */
public class RoteiroDemonstracao {

    // Saldo esperado ao final dos exemplos 4.1 e 4.2 (e mantido após E1 a E7)
    private static final String SALDO_ESPERADO = "R$ 2.499,60";

    // Operação que pode falhar. O Runnable do Java não aceita exceção checada,
    // por isso o roteiro define a sua própria interface funcional.
    @FunctionalInterface
    private interface Operacao {
        void executar() throws ControleDeGastosException;
    }

    private final OperacoesDeConta conta;

    public RoteiroDemonstracao() {
        try {
            // Conta própria do roteiro: não mistura com a conta do menu
            this.conta = new Conta(new Pessoa("Maria Souza"), new RepositorioEmMemoria<>());
        } catch (ControleDeGastosException e) {
            // Não acontece: o nome é fixo e válido
            throw new IllegalStateException("Falha ao criar a conta do roteiro.", e);
        }
    }

    public void executar() {
        titulo("ROTEIRO DE DEMONSTRAÇÃO — Conta de Maria Souza (saldo inicial R$ 0,00)");
        try {

            // PARTE 1 — CASOS PEDIDOS NO ENUNCIADO (seções 4.1, 4.2 e 4.3)


            // 4.1 — inserção das cinco transações válidas
            secao("4.1 — Inserção das cinco transações");
            Transacao t1 = new Receita("Empresa Alfa Ltda.", "Salário de outubro",
                    FormatadorMoeda.paraValor("3.500,00"), LocalDate.of(2026, 10, 1), Categoria.SALARIOS);
            Transacao t2 = new Despesa("Companhia de Energia", "Conta de luz de outubro",
                    FormatadorMoeda.paraValor("180,50"), LocalDate.of(2026, 10, 5), Categoria.LUZ);
            Transacao t3 = new Despesa("Supermercado Bom Preço", "Compras do mês",
                    FormatadorMoeda.paraValor("650,00"), LocalDate.of(2026, 10, 8), Categoria.ALIMENTACAO);
            Transacao t4 = new Receita("João Silva (cliente)", "Consultoria prestada",
                    FormatadorMoeda.paraValor("800,00"), LocalDate.of(2026, 10, 12), Categoria.HONORARIOS);
            Transacao t5 = new Despesa("Operadora Conecta", "Internet e celular",
                    FormatadorMoeda.paraValor("119,90"), LocalDate.of(2026, 10, 15), Categoria.COMUNICACOES);

            Transacao[] transacoes = {t1, t2, t3, t4, t5};   // inclusão: receitas e despesas como Transacao
            for (Transacao t : transacoes) {
                conta.inserir(t);
                System.out.printf("Inserida a transação %d (%s, %s). Saldo: %s%n",
                        t.getId(), t.getNome(), t.getCategoria(), FormatadorMoeda.formatar(conta.getSaldo()));
            }
            System.out.println();
            System.out.println(conta.extrato());

            // 4.2 — atualização e remoção
            secao("4.2 — Atualização e remoção");
            conta.atualizar(t3.getId(), FormatadorMoeda.paraValor("700,00"));
            System.out.println("Transação " + t3.getId() + " atualizada de R$ 650,00 para R$ 700,00. Saldo: "
                    + FormatadorMoeda.formatar(conta.getSaldo()) + " (esperado: R$ 3.299,60)");
            conta.remover(t4.getId());
            System.out.println("Transação " + t4.getId() + " (receita de R$ 800,00) removida. Saldo: "
                    + FormatadorMoeda.formatar(conta.getSaldo()) + " (esperado: R$ 2.499,60)");
            System.out.println();
            System.out.println(conta.extrato());

            // 4.3 — situações de exceção (cada uma capturada; a conta não pode mudar)
            secao("4.3 — Situações de exceção");
            casoDeErro("E1", "Inserir despesa de R$ 5.000,00 (Concessionária Veloz, Transporte)",
                    "SaldoInsuficienteException",
                    () -> conta.inserir(new Despesa("Concessionária Veloz", "Entrada do carro",
                            FormatadorMoeda.paraValor("5.000,00"), Categoria.TRANSPORTE)));
            casoDeErro("E2", "Inserir despesa de R$ -50,00 (Padaria Pão Quente, Alimentação)",
                    "ValorInvalidoException",
                    () -> conta.inserir(new Despesa("Padaria Pão Quente", "Café da manhã",
                            FormatadorMoeda.paraValor("-50,00"), Categoria.ALIMENTACAO)));
            casoDeErro("E3", "Inserir despesa com nome \"\" e descrição \"Compra\" (Alimentação, R$ 20,00)",
                    "NomeInvalidoOuNuloException",
                    () -> conta.inserir(new Despesa("", "Compra",
                            FormatadorMoeda.paraValor("20,00"), Categoria.ALIMENTACAO)));
            casoDeErro("E4", "Inserir despesa \"Farmácia Vida\" de R$ 40,00 sem categoria",
                    "CategoriaNaoDefinidaException",
                    () -> conta.inserir(new Despesa("Farmácia Vida", "Remédios",
                            FormatadorMoeda.paraValor("40,00"), null)));
            casoDeErro("E5", "Inserir receita com categoria \"Luz\" (categoria de despesa)",
                    "CategoriaNaoDefinidaException",
                    () -> conta.inserir(new Receita("Empresa Alfa Ltda.", "Bônus",
                            FormatadorMoeda.paraValor("100,00"), Categoria.LUZ)));
            casoDeErro("E6", "Remover a transação " + t1.getId() + " (receita de R$ 3.500,00)",
                    "SaldoInsuficienteException",
                    () -> conta.remover(t1.getId()));
            casoDeErro("E7", "Atualizar a transação " + t2.getId() + " (despesa de R$ 180,50) para R$ 9.000,00",
                    "SaldoInsuficienteException",
                    () -> conta.atualizar(t2.getId(), FormatadorMoeda.paraValor("9.000,00")));

            // Conferência final da parte obrigatória
            secao("Conferência do saldo final");
            String obtido = FormatadorMoeda.formatar(conta.getSaldo());
            System.out.println("Esperado: " + SALDO_ESPERADO);
            System.out.println("Obtido:   " + obtido);
            System.out.println(obtido.equals(SALDO_ESPERADO) ? "Resultado: OK" : "Resultado: DIVERGENTE");
            System.out.println();
            System.out.println(conta.extrato());

            // PARTE 2 — CASOS COMPLEMENTARES
            titulo("=== CASOS COMPLEMENTARES ===");
            System.out.println("Regras do enunciado que E1 a E7 não cobrem e recursos implementados a mais.");

            // C1 — Ordem de verificação (seção 3): (1) nome/descrição, (2) categoria, (3) valor, (4) saldo
            secao("C1 — Ordem de verificação: a primeira regra violada define a exceção");
            casoDeErro("C1.1", "Nome vazio + sem categoria + valor negativo → deve vencer o NOME (regra 1)",
                    "NomeInvalidoOuNuloException",
                    () -> conta.inserir(new Despesa("", "Compra",
                            FormatadorMoeda.paraValor("-10,00"), null)));
            casoDeErro("C1.2", "Descrição vazia + sem categoria → deve vencer a DESCRIÇÃO (regra 1)",
                    "NomeInvalidoOuNuloException",
                    () -> conta.inserir(new Despesa("Loja Centro", "",
                            FormatadorMoeda.paraValor("10,00"), null)));
            casoDeErro("C1.3", "Sem categoria + valor negativo → deve vencer a CATEGORIA (regra 2)",
                    "CategoriaNaoDefinidaException",
                    () -> conta.inserir(new Despesa("Loja Centro", "Compra",
                            FormatadorMoeda.paraValor("-10,00"), null)));
            casoDeErro("C1.4", "Receita com categoria de despesa + valor zero → deve vencer a CATEGORIA (regra 2)",
                    "CategoriaNaoDefinidaException",
                    () -> conta.inserir(new Receita("Empresa Alfa Ltda.", "Bônus",
                            FormatadorMoeda.paraValor("0"), Categoria.MORADIA)));
            casoDeErro("C1.5", "Valor negativo maior que o saldo → deve vencer o VALOR (regra 3)",
                    "ValorInvalidoException",
                    () -> conta.inserir(new Despesa("Loja Centro", "Compra",
                            FormatadorMoeda.paraValor("-99.999,00"), Categoria.LAZER)));
            casoDeErro("C1.6", "Tudo válido, mas valor maior que o saldo → sobra só o SALDO (regra 4)",
                    "SaldoInsuficienteException",
                    () -> conta.inserir(new Despesa("Loja Centro", "Compra",
                            FormatadorMoeda.paraValor("99.999,00"), Categoria.LAZER)));

            // C2 — Decisões explícitas do enunciado (seção 3)
            secao("C2 — Decisões explícitas do enunciado: zero e texto só com espaços");
            casoDeErro("C2.1", "Despesa de R$ 0,00 (o enunciado define que zero também é inválido)",
                    "ValorInvalidoException",
                    () -> conta.inserir(new Despesa("Padaria Pão Quente", "Café",
                            FormatadorMoeda.paraValor("0,00"), Categoria.ALIMENTACAO)));
            casoDeErro("C2.2", "Nome só com espaços \"   \"",
                    "NomeInvalidoOuNuloException",
                    () -> conta.inserir(new Despesa("   ", "Compra",
                            FormatadorMoeda.paraValor("20,00"), Categoria.ALIMENTACAO)));
            casoDeErro("C2.3", "Descrição nula",
                    "NomeInvalidoOuNuloException",
                    () -> conta.inserir(new Despesa("Padaria Pão Quente", null,
                            FormatadorMoeda.paraValor("20,00"), Categoria.ALIMENTACAO)));

            // C3 — Atualizações de categoria e de nome/descrição (seção 2.3) e as falhas de cada uma
            secao("C3 — Atualizações de categoria e de nome/descrição (sobrecarga de atualizar)");
            System.out.println("Transação " + t3.getId() + " antes das atualizações:");
            detalhe(t3.getId());

            conta.atualizar(t3.getId(), Categoria.SUPERMERCADO);
            System.out.println("C3.1 — Categoria da transação " + t3.getId()
                    + " trocada de Alimentação para Supermercado (o saldo não muda):");
            detalhe(t3.getId());
            System.out.println("   Saldo: " + FormatadorMoeda.formatar(conta.getSaldo()));
            System.out.println();

            conta.atualizar(t3.getId(), "Bom Preço Supermercados", "Compras do mês de outubro");
            System.out.println("C3.2 — Nome e descrição da transação " + t3.getId() + " corrigidos:");
            detalhe(t3.getId());
            System.out.println();

            casoDeErro("C3.3", "Trocar a categoria da despesa " + t3.getId()
                            + " para \"Salários\" (categoria de receita)",
                    "CategoriaNaoDefinidaException",
                    () -> conta.atualizar(t3.getId(), Categoria.SALARIOS));
            casoDeErro("C3.4", "Atualizar o valor da transação " + t3.getId() + " para R$ 0,00",
                    "ValorInvalidoException",
                    () -> conta.atualizar(t3.getId(), FormatadorMoeda.paraValor("0,00")));
            casoDeErro("C3.5", "Trocar nome e descrição com nome VÁLIDO e descrição VAZIA"
                            + " (o nome também não pode mudar)",
                    "NomeInvalidoOuNuloException",
                    () -> conta.atualizar(t3.getId(), "Nome que não deve ficar", ""));
            System.out.println("   Transação " + t3.getId()
                    + " depois da falha (nome e descrição continuam os mesmos):");
            detalhe(t3.getId());
            System.out.println();

            // C4 — Identificadores: id inexistente, transação repetida e id não reaproveitado
            secao("C4 — Identificadores");
            casoDeErro("C4.1", "Remover a transação 99 (não existe)",
                    "IdDesconhecidoException",
                    () -> conta.remover(99));
            casoDeErro("C4.2", "Atualizar o valor da transação 99 (não existe)",
                    "IdDesconhecidoException",
                    () -> conta.atualizar(99, FormatadorMoeda.paraValor("10,00")));
            casoDeErro("C4.3", "Inserir de novo a transação " + t1.getId() + " (o mesmo objeto, já registrado)",
                    "TransacaoJaRegistradaException",
                    () -> conta.inserir(t1));

            Transacao t6 = new Despesa("Padaria Pão Quente", "Café da manhã",
                    FormatadorMoeda.paraValor("15,00"), LocalDate.of(2026, 10, 20), Categoria.ALIMENTACAO);
            conta.inserir(t6);
            System.out.println("C4.4 — Nova despesa inserida depois da remoção da transação " + t4.getId() + ":");
            System.out.println("   Recebeu o ID " + t6.getId() + ". O ID " + t4.getId() + " não foi reaproveitado.");
            System.out.println("   Os IDs de " + (t5.getId() + 1) + " a " + (t6.getId() - 1)
                    + " foram usados por transações criadas e depois recusadas pela conta");
            System.out.println("   por saldo insuficiente (E1 e C1.6): o ID é gerado quando o objeto é criado.");
            System.out.println("   Saldo: " + FormatadorMoeda.formatar(conta.getSaldo()));
            System.out.println();

            // C5 — Extratos filtrados (sobrecarga de extrato) e DataInvalidaException
            secao("C5 — Extratos filtrados por categoria e por período (sobrecarga de extrato)");
            System.out.println("C5.1 — extrato(Categoria): só Luz");
            System.out.println(conta.extrato(Categoria.LUZ));
            System.out.println();
            System.out.println("C5.2 — extrato(Categoria) sem nenhuma transação: Lazer");
            System.out.println(conta.extrato(Categoria.LAZER));
            System.out.println();
            System.out.println("C5.3 — extrato(LocalDate, LocalDate): de 01/10/2026 a 10/10/2026");
            System.out.println(conta.extrato(LocalDate.of(2026, 10, 1), LocalDate.of(2026, 10, 10)));
            System.out.println();
            casoDeErro("C5.4", "Extrato com período invertido (de 31/10/2026 a 01/10/2026)",
                    "DataInvalidaException",
                    () -> conta.extrato(LocalDate.of(2026, 10, 31), LocalDate.of(2026, 10, 1)));

            // C6 — Conversão do valor digitado no padrão brasileiro (FormatadorMoeda.paraValor)
            secao("C6 — Leitura de valores no padrão brasileiro (ponto = milhar, vírgula = centavos)");
            String[] entradas = {"2400", "2.400", "2.400,00", "180,50", "1.234.567,89", "-50", "2.4", "2,400", "abc"};
            for (String entrada : entradas) {
                try {
                    System.out.printf("   %-14s → %s%n", "\"" + entrada + "\"",
                            FormatadorMoeda.formatar(FormatadorMoeda.paraValor(entrada)));
                } catch (NumberFormatException e) {
                    System.out.printf("   %-14s → recusado (fora do padrão brasileiro)%n", "\"" + entrada + "\"");
                }
            }
            System.out.println();

            // C7 — Polimorfismo de coerção: equals(Object) com instanceof e cast explícito
            secao("C7 — Coerção: equals(Object) compara transações pelo ID");
            System.out.println("   t1.equals(t1)          → " + t1.equals(t1));
            System.out.println("   t1.equals(t2)          → " + t1.equals(t2) + "  (IDs diferentes)");
            Object comoObject = t2;   // inclusão: a referência Object aponta para uma Despesa
            System.out.println("   t2.equals(comoObject)  → " + t2.equals(comoObject)
                    + "  (Object convertido para Transacao com cast)");
            System.out.println("   t1.equals(\"texto\")     → " + t1.equals("texto")
                    + " (não é Transacao: instanceof falha)");
            System.out.println();

            // Estado final depois dos casos complementares
            secao("Estado final da conta depois dos casos complementares");
            System.out.println(conta.extrato());

        } catch (ControleDeGastosException e) {
            // Só ocorre se uma operação que deveria dar certo falhar
            System.out.println("ERRO INESPERADO no roteiro: " + e.getMessage());
        }
    }

    /**
     * Executa uma operação que deve falhar, mostra a exceção capturada e
     * confere se a conta ficou exatamente como estava (saldo e extrato).
     */
    private void casoDeErro(String codigo, String tentativa, String excecaoEsperada, Operacao operacao) {
        System.out.println(codigo + " — " + tentativa);
        String extratoAntes = conta.extrato();
        String saldoAntes = FormatadorMoeda.formatar(conta.getSaldo());
        try {
            operacao.executar();
            System.out.println("   FALHOU: nenhuma exceção foi lançada (esperada: " + excecaoEsperada + ")");
        } catch (ControleDeGastosException e) {
            String obtida = e.getClass().getSimpleName();
            System.out.println("   Exceção:  " + obtida
                    + (obtida.equals(excecaoEsperada) ? " (OK)" : " (esperada: " + excecaoEsperada + ")"));
            System.out.println("   Mensagem: " + e.getMessage());
        }
        boolean contaIntacta = conta.extrato().equals(extratoAntes);
        System.out.println("   Saldo:    " + FormatadorMoeda.formatar(conta.getSaldo())
                + (contaIntacta ? " — conta inalterada (OK)" : " — CONTA ALTERADA (antes: " + saldoAntes + ")"));
        System.out.println();
    }

    /** Mostra o detalhamento (com descrição) de uma transação, recuado. */
    private void detalhe(int id) throws ControleDeGastosException {
        for (String linha : conta.detalhar(id).split(System.lineSeparator())) {
            System.out.println("      " + linha);
        }
    }

    private static void titulo(String texto) {
        System.out.println();
        System.out.println("##########################################################################");
        System.out.println("  " + texto);
        System.out.println("##########################################################################");
    }

    private static void secao(String texto) {
        System.out.println();
        System.out.println("----- " + texto + " -----");
    }
}