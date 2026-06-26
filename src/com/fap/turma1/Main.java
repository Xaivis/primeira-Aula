package com.fap.turma1;

public class Main {
    public static void main(String[] args) {

        CadastroAluno aluno1 = new CadastroAluno();
        aluno1.nome = "ivis";
        aluno1.email = "ivis@email.com";
        aluno1.idade = 43;
        aluno1.mensalidade = 1000.00;
        aluno1.desconto = 350.00;

//        CadastroAluno aluno2 = new CadastroAluno();
//        aluno2.nome = "Marcos";
//        aluno2.email = "marcos@email.com";
//        aluno2.idade = 25;

        aluno1.mensagemSistema();
        aluno1.exibirCurso("Teste de Software");

        double valorFinal = aluno1.calcularValorFinal();
        System.out.printf("o valor final é %.2f\n", valorFinal);

        double media = aluno1.calcularNota(7.5, 6, 8.5);
        System.out.printf("A média do aluno foi de %.1f\n", media);

        aluno1.verificarAprovacao(media);

    }
}
