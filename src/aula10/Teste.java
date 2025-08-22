package aula10;

import java.time.LocalDateTime;

public class Teste {
    public static void main(String[] args) {
        // só posso atribuir valores a atributos quando instancio o objeto.
        Pessoa pessoa = new Pessoa();
        pessoa.nome = "sdfs";
        
        //com exceção de atrbutos ou metodos astáticos.
        Pessoa.nome = "Livia";
      

        LocalDateTime.now(); 
        System.out.println("Nome: " + pessoa.nome);
        System.out.println("Nome: " + Pessoa.nome);
        
    }
}
