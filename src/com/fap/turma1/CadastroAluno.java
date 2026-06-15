package com.fap.turma1;

public class CadastroAluno {

    String nome;
    String email;
    int idade;

    void listarInformacoesAluno() {
        System.out.println("O nome do aluno é " + nome);
        System.out.println("Seu e-mail é " + email);
        System.out.println("Já a idade dele é " + idade);
    }
}
