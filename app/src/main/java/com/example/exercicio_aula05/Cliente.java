package com.example.exercicio_aula05;

public class Cliente {

    private final int id;
    private final String nome;
    private final String telefone;

    public Cliente(int id, String telefone, String nome) {
        this.id = id;
        this.telefone = telefone;
        this.nome = nome;
    }

    public int getId() {
        return id;
    }
    public String getTelefone() {
        return telefone;
    }
    public String getNome() {
        return nome;
    }
}
