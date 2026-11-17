package br.unb.fga.controlegastos.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;
import br.unb.fga.controlegastos.excecoes.*;
import br.unb.fga.controlegastos.util.FormatadorMoeda;

public abstract class Transacao implements Imprimivel {
    // Elemento estático: gerador sequencial único (não reaproveita ID após remoção)
    private static int proximoId = 1;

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
        validarValor(valor);

        this.id = proximoId++;
        this.nome = nome;
        this.descricao = descricao;
        this.valor = valor;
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

    private void validarValor(BigDecimal valor) throws ValorInvalidoException {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValorInvalidoException("O valor da transação deve ser maior que zero.");
        }
    }
    private void validarData(LocalDate data) throws DataInvalidaException {
        if (data == null) {
            throw new DataInvalidaException("A data da transação não pode ser nula.");
        }
    }

    // Método abstrato para polimorfismo de sobrescrita nas subclasses
    public abstract BigDecimal efeitoNoSaldo();



    // Implementação da interface Imprimivel
    @Override
    public String linhaDeExtrato(BigDecimal saldoAcumulado) {
        return String.format("%3d  %-8s %-26s %-14s %14s %14s", //!
                id, tipoEsperado, nome, categoria,
                FormatadorMoeda.formatar(efeitoNoSaldo()),
                FormatadorMoeda.formatar(saldoAcumulado));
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
        validarValor(valor);
        this.valor = valor;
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