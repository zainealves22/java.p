package aula8;

public class App {
    public static void main(String[] args) {
        //invocando os métodos construtores
        //para criação dos objetos 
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
        Aluno aluno5 = aluno3;

        //imprimir

        aluno1.imprimirDados(1);;
        aluno2.imprimirDados(2);;
        aluno3.imprimirDados(3);;

    }
}
