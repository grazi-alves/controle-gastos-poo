package br.unb.fga.controlegastos.modelo;

import br.unb.fga.controlegastos.excecoes.*;
import br.unb.fga.controlegastos.repositorio.RepositorioTransacoes;
import br.unb.fga.controlegastos.util.FormatadorMoeda;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;
import java.util.function.Predicate;

/**
 * Conta de um titular: guarda as transações (via repositório) e mantém o saldo.
 * Regra geral: o saldo nunca fica negativo e, se uma operação falha,
 * a conta permanece exatamente como estava.
 *
 * A Conta não imprime nada: os extratos são devolvidos como String e
 * quem decide onde mostrá-los é a camada de apresentação (app).
 */
public class Conta implements OperacoesDeConta {
    // Elementos estáticos: formatação comum a todos os extratos, de qualquer conta
    private static final String QUEBRA = System.lineSeparator();
    private static final String FORMATO_LINHA = "%3s  %-8s %-26s %-14s %14s %14s";
    private static final int LARGURA = 95;

    private BigDecimal saldo;
    private final Pessoa titular;
    private final RepositorioTransacoes<Transacao> repositorio;

    public Conta(Pessoa titular, RepositorioTransacoes<Transacao> repositorio) {
        this.titular = Objects.requireNonNull(titular, "A conta precisa de um titular.");
        this.repositorio = Objects.requireNonNull(repositorio, "A conta precisa de um repositório.");

        // Saldo inicial = soma dos efeitos do que já estiver no repositório (zero se vazio)
        this.saldo = BigDecimal.ZERO;
        for (Transacao t : repositorio.listarTodos()) {
            this.saldo = this.saldo.add(t.efeitoNoSaldo());
        }
    }

    // ? operações

    @Override
    public void inserir(Transacao t) throws TransacaoJaRegistradaException, SaldoInsuficienteException {
        Objects.requireNonNull(t, "A transação não pode ser nula.");
        if (repositorio.existe(t.getId())) {   // o mesmo objeto não entra duas vezes
            throw new TransacaoJaRegistradaException(
                    "A transação " + t.getId() + " já está registrada na conta.");
        }
        // Inclusão: recebe Receita ou Despesa; o efeito no saldo vem do polimorfismo de sobrescrita
        BigDecimal novoSaldo = saldo.add(t.efeitoNoSaldo());
        validarSaldo(novoSaldo,
                "Inserir '" + t.getNome() + "' de " + FormatadorMoeda.formatar(t.getValor()));

        repositorio.adicionar(t);   // só altera a conta depois de tudo validado
        saldo = novoSaldo;
    }
    @Override
    public String detalhar(int id) throws IdDesconhecidoException {
        Imprimivel item = repositorio.buscarPorId(id);   // uso pela interface Imprimivel
        return item.detalhamento();
    }


    @Override
    public TipoTransacao tipoDe(int id) throws IdDesconhecidoException {
        return repositorio.buscarPorId(id).getTipoEsperado();
    }

    @Override
    public void remover(int id) throws IdDesconhecidoException, SaldoInsuficienteException {
        Transacao t = repositorio.buscarPorId(id);
        BigDecimal novoSaldo = saldo.subtract(t.efeitoNoSaldo());   // desfaz o efeito
        validarSaldo(novoSaldo, "Remover a transação " + id);

        repositorio.removerPorId(id);
        saldo = novoSaldo;
    }

    // atualização (sobrecarga: mesmo nome, parâmetros diferentes)

    /** Troca a categoria; não altera o saldo. A validação do tipo é feita pela própria Transacao. */
    @Override
    public void atualizar(int id, Categoria categoria)
            throws IdDesconhecidoException, CategoriaNaoDefinidaException {
        repositorio.buscarPorId(id).setCategoria(categoria);
    }

    /** Troca o valor: saldo = saldo - efeito antigo + efeito novo. Valida tudo antes de alterar. */
    @Override
    public void atualizar(int id, BigDecimal valor)
            throws IdDesconhecidoException, ValorInvalidoException, SaldoInsuficienteException {
        Transacao t = repositorio.buscarPorId(id);
        BigDecimal novoSaldo = saldo.subtract(t.efeitoNoSaldo())
                .add(t.simularEfeito(valor));   // (3) valor
        validarSaldo(novoSaldo,                                      // (4) saldo
                "Atualizar a transação " + id + " para " + FormatadorMoeda.formatar(valor));

        t.setValor(valor);   // só altera depois de tudo validado
        saldo = novoSaldo;
    }

    /** Troca nome e descrição juntos: ou muda os dois, ou não muda nenhum. */
    @Override
    public void atualizar(int id, String nome, String descricao)
            throws IdDesconhecidoException, NomeInvalidoOuNuloException {
        Transacao t = repositorio.buscarPorId(id);
        String nomeAntigo = t.getNome();
        t.setNome(nome);
        try {
            t.setDescricao(descricao);
        } catch (NomeInvalidoOuNuloException e) {
            t.setNome(nomeAntigo);   // desfaz o nome se a descrição for inválida
            throw e;
        }
    }

    //extratos (sobrecarga)

    @Override
    public String extrato() {
        return montarExtrato("EXTRATO", t -> true);
    }

    @Override
    public String extrato(Categoria c) {
        Objects.requireNonNull(c, "A categoria não pode ser nula.");
        return montarExtrato("EXTRATO (" + c + ")", t -> t.getCategoria() == c);
    }

    @Override
    public String extrato(LocalDate de, LocalDate ate) throws DataInvalidaException {
        if (de == null || ate == null) {
            throw new DataInvalidaException("As datas do período não podem ser nulas.");
        }
        if (de.isAfter(ate)) {
            throw new DataInvalidaException("A data inicial não pode ser depois da data final.");
        }
        return montarExtrato("EXTRATO (" + de + " a " + ate + ")",
                t -> !t.getData().isBefore(de) && !t.getData().isAfter(ate));
    }

    /**
     * Percorre todas as transações na ordem de registro, acumulando o saldo,
     * e inclui só as que passam no filtro (o saldo mostrado é sempre o da conta).
     */
    private String montarExtrato(String titulo, Predicate<Transacao> filtro) {
        StringBuilder sb = new StringBuilder();
        sb.append("==================== ").append(titulo).append(" — ")
                .append(titular.getNome()).append(" ====================").append(QUEBRA);
        sb.append(String.format(FORMATO_LINHA, "ID", "Tipo", "Nome", "Categoria", "Valor", "Saldo"))
                .append(QUEBRA);

        BigDecimal acumulado = BigDecimal.ZERO;
        boolean encontrouAlguma = false;
        for (Transacao t : repositorio.listarTodos()) {   // inclusão: Receita e Despesa tratadas como Transacao
            acumulado = acumulado.add(t.efeitoNoSaldo());
            if (filtro.test(t)) {
                Imprimivel linha = t;                     // uso pela interface Imprimivel
                sb.append(linha.linhaDeExtrato(acumulado)).append(QUEBRA);
                encontrouAlguma = true;
            }
        }
        if(!encontrouAlguma){
            sb.append("Ainda não há transações para exibir.").append(QUEBRA);
        }
        sb.append("-".repeat(LARGURA)).append(QUEBRA);
        sb.append("SALDO FINAL: ").append(FormatadorMoeda.formatar(saldo));
        return sb.toString();
    }


    // consultas

    @Override
    public BigDecimal getSaldo() {
        return saldo;
    }

    public Pessoa getTitular() {
        return titular;
    }


    /** Totais de receitas e despesas, mais o saldo atual. */
    public String resumoPorTipo() {
        return String.format("Receitas: %s%nDespesas: %s%nSaldo:    %s",
                FormatadorMoeda.formatar(somar(TipoTransacao.RECEITA)),
                FormatadorMoeda.formatar(somar(TipoTransacao.DESPESA)),
                FormatadorMoeda.formatar(saldo));
    }

    // auxiliares

    private BigDecimal somar(TipoTransacao tipo) {
        BigDecimal total = BigDecimal.ZERO;
        for (Transacao t : repositorio.listarTodos()) {
            if (t.getTipoEsperado() == tipo) {
                total = total.add(t.getValor());
            }
        }
        return total;
    }

    /** Verificação 4 da ordem do enunciado: o saldo nunca pode ficar negativo. */
    private void validarSaldo(BigDecimal novoSaldo, String operacao) throws SaldoInsuficienteException {
        if (novoSaldo.compareTo(BigDecimal.ZERO) < 0) {
            throw new SaldoInsuficienteException(operacao + " deixaria o saldo negativo (disponível: "
                    + FormatadorMoeda.formatar(saldo) + ", resultante: "
                    + FormatadorMoeda.formatar(novoSaldo) + ").");
        }
    }
}