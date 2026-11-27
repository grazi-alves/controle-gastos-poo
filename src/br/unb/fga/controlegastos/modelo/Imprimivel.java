package br.unb.fga.controlegastos.modelo;

import java.math.BigDecimal;

public interface Imprimivel {
	String linhaDeExtrato(BigDecimal saldoAcumulado);
	String detalhamento();
}
