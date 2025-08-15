package classroom;

public class CadastroProduto {
    
    public static void main(String[] args) {
        Produto p1 = new Produto(); 
        p1.id =  10;
        p1.nome = " Gloss";
        p1.descricao = " Gloss Lip Bunny - FRAN by Franciny Ehlke";
        p1.codigoBarras = " 102256786";
        p1.valor =  78.90;

        Produto p2 = new Produto (14,"Máscara de Cílios", "Máscara de Cílios Maravicherry - FRAN by Franciny Ehlke", "10225699",65.90); 
        Produto p3 = new Produto(16,"Corretivo","Corretivo Stick cover - FRAN by Franciny Ehlke","10225609", 55.90); 


         System.out.println("---PRODUTO 1---");
         p1.imprimir();
         System.out.println("---PRODUTO 2---");
         p2.imprimir();
         System.out.println("---PRODUTO 3---");
        p3.imprimir();

    }
}
