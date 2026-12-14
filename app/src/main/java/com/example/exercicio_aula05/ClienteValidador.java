package com.example.exercicio_aula05;

public class ClienteValidador {

    public static void validar(String nome, String telefone) throws DadosInvalidosExcepetion{
        if(nome == null || nome.trim().isEmpty()) {
            throw new DadosInvalidosExcepetion("Informe o nome.");
        }

        if(telefone == null || !telefone.matches("\\d{10,11}")){
            throw new DadosInvalidosExcepetion("O telefone deve conter 10 ou 11 dígitos numéricos");
        }
    }

}
