package exemplos.aula3;

import java.util.Scanner;

public class exemplo05 {
    public static void main(String[] args) {
        //camelCase
        String nomeAluno;
        double nota1 = 0, nota2 = 0;
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite seu nome:");
         nomeAluno = input.nextLine();
        
         System.out.print("digite nota 1:");
         nota1 = input.nextDouble();

         System.out.print("digite nota 2: ");
         nota2 = input.nextDouble();
        
         double media = (nota1 + nota2) / 2;

         System.out.println("média: " + media);
         
         if (media >= 6){
            System.out.println("APROVADO(A)");  
            if (media == 10) {
                System.out.println("divouu," + nomeAluno);
            }          
         } else {
             System.out.println("REPROVADO(A)");
         }
            
        }
}
