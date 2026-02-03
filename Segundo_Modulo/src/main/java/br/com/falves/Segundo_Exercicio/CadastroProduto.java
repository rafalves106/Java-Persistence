/**
 * @author falvesmac
 */

package br.com.falves.Segundo_Exercicio;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import br.com.falves.sample.Produto;

public class CadastroProduto {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("loja-ecommerce");
        EntityManager em = emf.createEntityManager();

        Produto produto = new Produto();
        produto.setNome("Xiaomi Redmi");
        produto.setPreco(1200.0);

        em.getTransaction().begin();
        em.persist(produto);
        em.getTransaction().commit();
        System.out.println("✅ Produto salvo com sucesso no banco de dados.");

        Produto p = em.find(Produto.class, 1L);
        System.out.println("Produto recuperado do banco: " + p.getNome() + " | Preço: " + p.getPreco());

        em.close();
        emf.close();
    }
}