package br.unb.fga.controlegastos.modelo;

import br.unb.fga.controlegastos.excecoes.NomeInvalidoOuNuloException;

public class Pessoa {
    private final String nome;
    public Pessoa(String nome) throws NomeInvalidoOuNuloException {
        if (nome == null || nome.isBlank()) {
            throw new NomeInvalidoOuNuloException("O nome do titular não pode ser nulo ou vazio.");
        }
        this.nome=nome;
    }

    public String getNome() {
        return nome;
    }
}
