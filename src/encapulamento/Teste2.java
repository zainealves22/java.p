package encapulamento;

public class Teste2 {
    public static void main(String[] args) {
        Pessoa p = new Pessoa();
        p.setIdade(18);
        p.setNome("Maria");

        System.out.println("NOME: " + p.getNome());
        System.out.println("IDADE: " + p.getIdade());
    }
}
