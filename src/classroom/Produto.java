package classroom;

public class Produto {
     public int id;
     public String nome;
     public String descricao;
     public String codigoBarras;
     public double valor;

     public Produto(){

     }
     public Produto ( int id, String nome, String descricao, String codigoBarras, double valor){
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.codigoBarras = codigoBarras;
        this.valor = valor;
}

     public void imprimir(){
        System.out.println("id: " + this.id);
        System.out.println("nome: " + this.nome);
        System.out.println("descricao: " + this.descricao);
        System.out.println("codigoBarras: " + this.codigoBarras);
        System.out.println("valor:  " + this.valor + "\n");
     }
}
