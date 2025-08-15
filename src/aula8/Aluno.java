package aula8;
// 13.06.25
public class Aluno {

    public int id;
    public String nome;
    public String matricula;
    public int idade;
    
    //declarando explicitamente o método construtor vazio
    public Aluno(){
        System.out.println("chamou o construtor vazio!");
    }

    public Aluno(String n){
        this.nome = n; 
    }
    public Aluno( int id, String nome, String matricula, int idade){
        this.id = id; 
        this.nome = nome; 
        this.matricula = matricula; 
        this.idade = idade; 
    }

    // assinatura:
    // proteção + retorno + nome = parâmetros
    public void imprimirDados(){
        System.out.println("ID: " +  id);
        System.out.println("Nome: " + nome);
        System.out.println("Matricula: " + matricula);
        System.out.println("Idade: " + idade);
    } 
    //sobrecarga de metodo = repetição da emsma assinatura
    //mudando apenas o parâmetro
    public void imprimirDados(int ordem){
        System.out.println("Aluno: " + ordem);
        imprimirDados();
    }
    
}