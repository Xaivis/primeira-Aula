package com.fap.turma1;

public class Main {
    public static void main(String[] args) {

        CadastroAluno aluno1 = new CadastroAluno();
        aluno1.nome = "ivis";
        aluno1.email = "ivis@email.com";
        aluno1.idade = 43;

        CadastroAluno aluno2 = new CadastroAluno();
        aluno2.nome = "Marcos";
        aluno2.email = "marcos@email.com";
        aluno2.idade = 25;

        aluno1.listarInformacoesAluno();
        aluno2.listarInformacoesAluno();


    }
}
