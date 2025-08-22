package encapulamentoTeste;

import encapulamento.Pessoa;

public class Teste {
    public static void main(String[] args) {
        Pessoa p = new Pessoa();
        p.setIdade(22);
        p.setNome("Lívia");

        System.out.println("NOME: " + p.getNome());
        System.out.println("IDADE: " + p.getIdade());
    }
}
