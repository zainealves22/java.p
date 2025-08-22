package encapulamento;

public class Pessoa {
    private String nome;
    private int idade;

    //codigo boiler plate = repetitivos padroes.
    public String getNome(){
        return this.nome;
    }
    public int getIdade(){
        return this.idade;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public void setIdade(int idade){
        if (idade < 0) {
        System.out.println("valor inválido!");
        }else{ 
        this.idade = idade;
        }
    }

}
// linha da class, lâmpada e gerar get. 