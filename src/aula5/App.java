package aula5;

public class App {
    public static void main(String[] args) {
       Aluno aluno1 = new Aluno();
       Aluno aluno2 = new Aluno();
       Aluno aluno3 = new Aluno();

       aluno1.id = 22;
       aluno1.nome = "Zaíne";
       aluno1.matricula = "100221022";
       aluno1.idade = 17;

       aluno2.id = 12;
       aluno2.nome = "Adna";
       aluno2.matricula = "101210122";
       aluno2.idade = 16;

       aluno3.id = 21;
       aluno3.nome = "Livia";
       aluno3.matricula = "212322242";
       aluno3.idade = 17;

       Aluno aluno4 = aluno3;


    System.out.println("\nAluno 1: " + aluno1);
    System.out.println("ID: " + aluno1. id);
    System.out.println("Nome: " + aluno1.nome);
    System.out.println("Matricula: " + aluno1.matricula);
    System.out.println("Idade: " + aluno1.idade);

    System.out.println("\nAluno 2:" + aluno2);
    System.out.println("ID: " + aluno2. id);
    System.out.println("Nome: " + aluno2.nome);
    System.out.println("Matricula: " + aluno2.matricula);
    System.out.println("Idade: " + aluno2.idade);


    System.out.println("\nAluno 3:" + aluno3);
    System.out.println("ID: " + aluno3. id);
    System.out.println("Nome: " + aluno3.nome);
    System.out.println("Matricula: " + aluno3.matricula);
    System.out.println("Idade: " + aluno3.idade);

    System.out.println("\nAluno 4:" + aluno4);
    System.out.println("ID: " + aluno4. id);
    System.out.println("Nome: " + aluno4.nome);
    System.out.println("Matricula: " + aluno4.matricula);
    System.out.println("Idade: " + aluno4.idade);


    }
}
