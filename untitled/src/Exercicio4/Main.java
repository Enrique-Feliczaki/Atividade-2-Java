package Exercicio4;

public class Main{
    public static void main(String[] args) {
        Pedido pedido = new Pedido();
        pedido.adicionarItem("Notebook", 1, 3000.0);
        pedido.adicionarItem("Mouse", 2, 50.0);
        pedido.adicionarItem("Teclado", 1, 150.0);

        pedido.removerItem("Mouse");

        System.out.println("Valor total: " + pedido.valorTotal());
    }
}

