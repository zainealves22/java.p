package aula5;

public class Aluno {
    public int id;
    public String nome;
    public String matricula;
    public int idade;

    // assinatura:
    // proteção + retorno + nome = parmetros
    public void imprimirDados(){
        System.out.println("ID: " +  id);
        System.out.println("Nome: " + nome);
        System.out.println("Matricula: " + matricula);
        System.out.println("Idade: " + idade);

    } 

    public void main(int ordem){
        System.out.println("Aluno: " + ordem);
        System.out.println("ID: " +  id);
        System.out.println("Nome: " + nome);
        System.out.println("Matricula: " + matricula);
        System.out.println("Idade: " + idade);

    }

}
