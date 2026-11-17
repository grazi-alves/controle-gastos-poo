package br.unb.fga.controlegastos.modelo;
import java.util.Arrays;
import java.util.List;
public enum Categoria {
	
	    // Receitas
		SALARIOS("Salários", TipoTransacao.RECEITA),
		HONORARIOS("Honorários", TipoTransacao.RECEITA),
		RENDIMENTOS("Rendimentos", TipoTransacao.RECEITA),
		FREELANCE("Trabalho freelance", TipoTransacao.RECEITA),
		VENDAS("Vendas", TipoTransacao.RECEITA),
		ALUGUEIS_RECEBIDOS("Aluguéis recebidos", TipoTransacao.RECEITA),
		INVESTIMENTOS("Investimentos", TipoTransacao.RECEITA),
		BONIFICACOES("Bonificações e 13º", TipoTransacao.RECEITA),
		REEMBOLSOS("Reembolsos", TipoTransacao.RECEITA),
		PENSAO("Pensão e benefícios", TipoTransacao.RECEITA),
		PRESENTES("Presentes e doações recebidas", TipoTransacao.RECEITA),
		OUTRAS_RECEITAS("Outras receitas", TipoTransacao.RECEITA),

	    // Despesas
		MORADIA("Moradia", TipoTransacao.DESPESA),
		LUZ("Luz", TipoTransacao.DESPESA),
		AGUA("Água", TipoTransacao.DESPESA),
		GAS("Gás", TipoTransacao.DESPESA),
		COMUNICACOES("Comunicações", TipoTransacao.DESPESA),
		ALIMENTACAO("Alimentação", TipoTransacao.DESPESA),
		SUPERMERCADO("Supermercado", TipoTransacao.DESPESA),
		TRANSPORTE("Transporte", TipoTransacao.DESPESA),
		COMBUSTIVEL("Combustível", TipoTransacao.DESPESA),
		SAUDE("Saúde", TipoTransacao.DESPESA),
		EDUCACAO("Educação", TipoTransacao.DESPESA),
		LAZER("Lazer", TipoTransacao.DESPESA),
		VESTUARIO("Vestuário", TipoTransacao.DESPESA),
		ASSINATURAS("Assinaturas e streaming", TipoTransacao.DESPESA),
		SEGUROS("Seguros", TipoTransacao.DESPESA),
		IMPOSTOS("Impostos e taxas", TipoTransacao.DESPESA),
		DIVIDAS("Dívidas e financiamentos", TipoTransacao.DESPESA),
		PETS("Animais de estimação", TipoTransacao.DESPESA),
		VIAGENS("Viagens", TipoTransacao.DESPESA),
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

	/*
    Aqui vamos fazer o metodo que vai criar a lista com o filtro correto, primeiro
    temos um metodo que vai receber um valor tipo que seja de TipoTransacao, depois ele
    vai iniciar um arraya passando por todos os valores de categoria depois passa pelo
    filtro se aquela categoria tem o tipo igual do escolhido e por fim os que forem iguais
    se tornam uma lista de fato.
 */
	public static List<Categoria> porTipo(TipoTransacao tipo) {
		return Arrays.stream(values())
				.filter(c -> c.tipo == tipo)
				.toList();
	}

	//! sobrescrevi o metodo toString() normal dessa classe e agora em vez de retornar SALARIO vai ser Salários
	@Override
	public String toString() {
		return nome;
	}
}


