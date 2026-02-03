/**
 * @author falvesmac
 */

package br.com.falves.Projeto_Modulo;

import br.com.falves.sample.Produto;

public class Main {
    public static void main(String[] args) {
        LojaDAO lojaDAO = new LojaDAO();

        Cliente c = new Cliente();
        c.setNome("Rafael Alves");

        Produto p1 = new Produto();
        p1.setNome("Notebook Mac");
        p1.setPreco(5000.0);

        Produto p2 = new Produto();
        p2.setNome("Iphone 15 Pro Max");
        p2.setPreco(4000.0);

        Pedido pedido = new Pedido();
        pedido.setCliente(c);
        pedido.getProdutos().add(p1);
        pedido.getProdutos().add(p2);

        System.out.println("Iniciando salvamento em cascasta...");
        lojaDAO.salvarPedido(pedido);
    }
}