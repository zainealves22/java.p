package aula9;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.nome = "Adna Zaine";
        aluno1.idade = 18;
        
        Matricula mat = new Matricula();
        mat.status = "Matriculado";
        mat.codigo = "20250704";
        mat.data = LocalDateTime.now();
        mat.aluno = aluno1;

        System.out.println("\tDados Matricula");
        System.out.println("Aluno: " + mat.aluno.nome);
        System.out.println("Idade: " + mat.aluno.idade);
        System.out.println("Matricula: " + mat.aluno.codigo);
        System.out.println("Status: " + mat.aluno.status);
        System.out.println("Data: " + mat.aluno.data);
       

    }
}
