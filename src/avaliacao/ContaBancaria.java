package avaliacao;

import java.util.List;

public class ContaBancaria {
    public int id;
    public String titular;
    public String numero;
    public String agencia;
    public double saldo;
    public double limite;
    public String tipo;
    public List<Transacao> transacoes;
}
 