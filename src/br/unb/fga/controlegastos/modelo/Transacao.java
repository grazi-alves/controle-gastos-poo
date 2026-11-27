package br.unb.fga.controlegastos.modelo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import br.unb.fga.controlegastos.excecoes.*;
import br.unb.fga.controlegastos.util.FormatadorMoeda;

public abstract class Transacao implements Imprimivel {
    // Elemento estático: gerador sequencial único (não reaproveita ID após remoção)
    private static int proximoId = 1;
    private static final DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private final int id;
    private String nome;
    private String descricao;
    private BigDecimal valor;
    private LocalDate data;
    private Categoria categoria;
    private final TipoTransacao tipoEsperado;

    // Construtor principal (protected: apenas subclasses podem instanciar)
    protected Transacao(
            String nome,
            String descricao,
            BigDecimal valor,
            LocalDate data,
            Categoria categoria,
            TipoTransacao tipoEsperado
        ) throws ControleDeGastosException {
        
        // Ordem obrigatória de validação (Seção 3): (1) nome e descrição -> (2) categoria -> (3) valor
        validarTexto(nome, "Nome");
        validarTexto(descricao, "Descrição");
        validarCategoria(categoria, tipoEsperado);
        BigDecimal valorEmCentavos = validarValor(valor);
        this.id = proximoId++;
        this.nome = nome;
        this.descricao = descricao;
        this.valor = valorEmCentavos;
        this.data = (data != null) ? data : LocalDate.now();
        this.categoria = categoria;
        this.tipoEsperado= tipoEsperado;
    }

    // Sobrecarga de construtor: omite a data e assume a data atual . seria mais funcional se o projeto rodasse em algum local alem do console
    protected Transacao(
            String nome,
            String descricao,
            BigDecimal valor,Categoria categoria,
            TipoTransacao tipoEsperado
    )throws ControleDeGastosException {
        this(nome, descricao, valor, LocalDate.now(), categoria, tipoEsperado);
    }

    // Métodos privados de validação (Encapsulamento)
    private void validarTexto(String texto, String campo) throws NomeInvalidoOuNuloException {
        if (texto == null || texto.isBlank()) {
            throw new NomeInvalidoOuNuloException(campo + " da transação não pode ser nulo ou vazio.");
        }
    }

    private void validarCategoria(Categoria categoria, TipoTransacao tipoEsperado) throws CategoriaNaoDefinidaException {
        if (categoria == null) {
            throw new CategoriaNaoDefinidaException("A transação deve possuir uma categoria.");
        }
        if (categoria.getTipo() != tipoEsperado) {
            throw new CategoriaNaoDefinidaException(
                "Categoria '" + categoria.getNome() + "' é incompatível com o tipo " + tipoEsperado + "."
            );
        }
    }

    private BigDecimal validarValor(BigDecimal valor) throws ValorInvalidoException {
        if (valor == null) {
            throw new ValorInvalidoException("O valor da transação não pode ser nulo.");
        }
        BigDecimal emCentavos = valor.setScale(2, RoundingMode.HALF_EVEN);
        if (emCentavos.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValorInvalidoException("O valor da transação deve ser maior que zero.");
        }
        return emCentavos;

    }
    private void validarData(LocalDate data) throws DataInvalidaException {
        if (data == null) {
            throw new DataInvalidaException("A data da transação não pode ser nula.");
        }
    }

    // Método abstrato para polimorfismo de sobrescrita nas subclasses
    protected abstract BigDecimal aplicarSinal(BigDecimal valor);
    public BigDecimal efeitoNoSaldo() {
        return aplicarSinal(valor);
    }

    // Acesso de pacote: calcula o efeito de um novo valor sem alterar a transação
    BigDecimal simularEfeito(BigDecimal novoValor) throws ValorInvalidoException {
        return aplicarSinal(validarValor(novoValor));
    }

    // Polimorfismo de COERÇÃO: o parâmetro chega como Object e, depois da
    // verificação com instanceof, é convertido explicitamente para Transacao.
    // Usado pelo List.remove(Object) em RepositorioEmMemoria.removerPorId().
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Transacao)) {
            return false;
        }
        Transacao outra = (Transacao) o;   // cast explícito de referência
        return this.id == outra.id;
    }

    // Contrato do Java: quem sobrescreve equals também sobrescreve hashCode

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    // Implementação da interface Imprimivel
    @Override
    public String linhaDeExtrato(BigDecimal saldoAcumulado) {
        return String.format("%3d  %-8s %-26s %-14s %14s %14s",
                id, tipoEsperado, nome, categoria,
                FormatadorMoeda.formatarComSinal(efeitoNoSaldo()),
                FormatadorMoeda.formatar(saldoAcumulado));
    }
    @Override
    public String detalhamento() {
        return    "ID:        " + id + System.lineSeparator()
                + "Tipo:      " + tipoEsperado + System.lineSeparator()
                + "Nome:      " + nome + System.lineSeparator()
                + "Descrição: " + descricao + System.lineSeparator()
                + "Valor:     " + FormatadorMoeda.formatar(valor) + System.lineSeparator()
                + "Data:      " + data.format(formatoData) + System.lineSeparator()
                + "Categoria: " + categoria;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public LocalDate getData() {
        return data;
    }

    public Categoria getCategoria() {
        return categoria;
    }
    public TipoTransacao getTipoEsperado() {
        return tipoEsperado;
    }



    // Setters públicos com validação (usados na atualização de dados textuais)
    public void setNome(String nome) throws NomeInvalidoOuNuloException {
        validarTexto(nome, "Nome");
        this.nome = nome;
    }

    public void setDescricao(String descricao) throws NomeInvalidoOuNuloException {
        validarTexto(descricao, "Descrição");
        this.descricao = descricao;
    }

    // Modificador de pacote (package-private): apenas classes do pacote 'modelo' (como Conta) podem alterar valor e categoria
    void setValor(BigDecimal valor) throws ValorInvalidoException {
        this.valor =validarValor(valor);
    }

    void setCategoria(Categoria categoria ) throws CategoriaNaoDefinidaException {
        validarCategoria(categoria, this.tipoEsperado);
        this.categoria = categoria;
    }
    public void setData(LocalDate data) throws DataInvalidaException {
        validarData(data);
        this.data = data;
    }
}