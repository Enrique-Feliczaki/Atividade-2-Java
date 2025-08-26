package Exercicio4;

import java.util.ArrayList;

public class Pedido {
    private ArrayList<ItemPedido> itens;

    public Pedido() {
        itens = new ArrayList<>();
    }

    public void adicionarItem(String produto, int qtd, double preco) {
        itens.add(new ItemPedido(produto, qtd, preco));
    }

    public void removerItem(String produto) {
        itens.removeIf(item -> item.getProduto().equals(produto));
    }

    public double valorTotal() {
        double total = 0;
        for (ItemPedido item : itens) {
            total += item.getTotal();
        }
        return total;
    }
}

