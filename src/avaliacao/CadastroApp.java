package avaliacao;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CadastroApp {
    public static void main(String[] args) {
        Transacao transacao1 = new Transacao();
        transacao1.id = 22;
        transacao1.tipo = "Saque";
        transacao1.valor = 1000.0;
        transacao1.dataHora = LocalDateTime.now();
        transacao1.status = "Finalizada";

        Transacao transacao2 = new Transacao(21, "Depósito", 2000.0, LocalDateTime.now(), "Cancelada");

        Transacao transacao3 = new Transacao(23, "Saque", 4500.0, LocalDateTime.now(), "Finalizada");

        List<Transacao> transacoes = new ArrayList<>();
        transacoes.add (transacao1); 
        transacoes.add (transacao2);
        transacoes.add (transacao3);

        ContaBancaria contaBancaria = new ContaBancaria();
        contaBancaria.id = 222;
        contaBancaria.titular = "Lívia Maria Silva Lima";
        contaBancaria.numero = "1234 5432 6789 1010";
        contaBancaria.agencia = "Nubank";
        contaBancaria.saldo = 1200.0;
        contaBancaria.limite = 2000.0;
        contaBancaria.tipo = "corrente";
        contaBancaria.transacoes = transacoes;

        System.out.println("\t SEU CUPOM ");
        System.out.println("\nID: " + contaBancaria.id);
        System.out.println("TITULAR: " + contaBancaria.titular);
        System.out.println("NÚMERO: " +  contaBancaria.numero);
        System.out.println("AGÊNCIA " + contaBancaria.agencia);
        System.out.println("SALDO " + contaBancaria.saldo);
        System.out.println("LIMITE " + contaBancaria.limite);
        System.out.println("TIPO " + contaBancaria.tipo);

        for(Transacao transacao : contaBancaria.transacoes){System.out.println("\nID : " + transacao.id);
        System.out.println("TIPO : " + transacao.tipo);
        System.out.println("VALOR : " + transacao.valor);
        System.out.println("DATA E HORA : " + transacao.dataHora);
        System.out.println("STATUS: " + transacao.status);
    
    }

    }
}
