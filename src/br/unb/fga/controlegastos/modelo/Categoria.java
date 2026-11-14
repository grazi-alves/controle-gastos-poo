package br.unb.fga.controlegastos.modelo;

public enum Categoria {
	
	    // Receitas
	    SALARIOS("Salários", TipoTransacao.RECEITA),
	    HONORARIOS("Honorários", TipoTransacao.RECEITA),
	    RENDIMENTOS("Rendimentos", TipoTransacao.RECEITA),
	    OUTRAS_RECEITAS("Outras receitas", TipoTransacao.RECEITA),

	    // Despesas
	    MORADIA("Moradia", TipoTransacao.DESPESA),
	    LUZ("Luz", TipoTransacao.DESPESA),
	    AGUA("Água", TipoTransacao.DESPESA),
	    COMUNICACOES("Comunicações", TipoTransacao.DESPESA),
	    ALIMENTACAO("Alimentação", TipoTransacao.DESPESA),
	    TRANSPORTE("Transporte", TipoTransacao.DESPESA),
	    SAUDE("Saúde", TipoTransacao.DESPESA),
	    EDUCACAO("Educação", TipoTransacao.DESPESA),
	    LAZER("Lazer", TipoTransacao.DESPESA),
	    OUTRAS_DESPESAS("Outras despesas", TipoTransacao.DESPESA);

	    private final String nome;
	    private final TipoTransacao tipo;

	    Categoria(String nome, TipoTransacao tipo) {
	        this.nome = nome;
	        this.tipo = tipo;
	    }

	    public String getNome() {
	        return nome;
	    }

	    public TipoTransacao getTipo() {
	        return tipo;
	    }
	}


