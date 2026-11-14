package br.unb.fga.controlegastos.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;
import br.unb.fga.controlegastos.excecoes.*;

public abstract class Transacao implements Imprimivel {
    // Elemento estático: gerador sequencial único (não reaproveita ID após remoção)
    private static int proximoId = 1;

    private final int id;
    private String nome;
    private String descricao;
    protected BigDecimal valor; // protected: acesso direto pelas subclasses Receita e Despesa
    private LocalDate data;
    private Categoria categoria;

    // Construtor principal (protected: apenas subclasses podem instanciar)
    protected Transacao(String nome, String descricao, BigDecimal valor, LocalDate data, 
                        Categoria categoria, TipoTransacao tipoEsperado) 
                        throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        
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
    }

    // Sobrecarga de construtor: omite a data e assume a data atual
    protected Transacao(String nome, String descricao, BigDecimal valor, 
                        Categoria categoria, TipoTransacao tipoEsperado) 
                        throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        this(nome, descricao, valor, LocalDate.now(), categoria, tipoEsperado);
    }

    // Métodos privados de validação (Encapsulamento)
    private void validarTexto(String texto, String campo) throws NomeInvalidoOuNuloException {
        if (texto == null || texto.trim().isEmpty()) {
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

    // Método abstrato para polimorfismo de sobrescrita nas subclasses
    public abstract BigDecimal efeitoNoSaldo();

    // Método auxiliar abstrato para identificar o tipo no extrato
    protected abstract String getTipoTexto();

    // Implementação da interface Imprimivel
    @Override
    public String linhaDeExtrato(BigDecimal saldoAcumulado) {
        return String.format("%2d  %-8s %-25s %-15s %+10.2f %12.2f",
                id, getTipoTexto(), nome, categoria.getNome(), efeitoNoSaldo(), saldoAcumulado);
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

    void setCategoria(Categoria categoria, TipoTransacao tipoEsperado) throws CategoriaNaoDefinidaException {
        validarCategoria(categoria, tipoEsperado);
        this.categoria = categoria;
    }
}