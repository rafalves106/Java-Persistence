/**
 * @author falvesmac
 */

package br.com.falves.Projeto_Modulo;

import br.com.falves.sample.Produto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class LojaDAO {
    private final EntityManagerFactory emf = Persistence.createEntityManagerFactory("loja-ecommerce");
    private final EntityManager em = emf.createEntityManager();

    public EntityManagerFactory getEmf() {
        return emf;
    }

    public EntityManager getEm() {
        return em;
    }

    void cadastrarCliente(Cliente c){
        em.getTransaction().begin();
        em.persist(c);
        em.getTransaction().commit();
        System.out.println("✅ Cliente cadastrado com sucesso no banco de dados.");
    };

    void cadastrarProduto(Produto p){
        em.getTransaction().begin();
        em.persist(p);
        em.getTransaction().commit();
        System.out.println("✅ Produto cadastrado com sucesso no banco de dados.");
    };

    Produto buscarProdutoPorId(Long id){
        System.out.println("Retornando produto com id: " + id);

        String jpql = "SELECT p FROM Produto p WHERE p.id = :id";
        var query = em.createQuery(jpql, Produto.class);
        query.setParameter("id", id);

        return query.getSingleResult();
    };

    Cliente buscarClientePorId(Long id){
        System.out.println("Retornando cliente com id: " + id);

        String jpql = "SELECT c FROM Cliente c WHERE c.id = :id";
        var query = em.createQuery(jpql, Cliente.class);
        query.setParameter("id", id);

        return query.getSingleResult();
    };

    void salvarPedido(Pedido p){
        System.out.println("Salvando pedido do cliente: " + p.getCliente().getNome());

        em.getTransaction().begin();
        em.persist(p);
        em.getTransaction().commit();
        System.out.println("✅ Pedido cadastrado com sucesso no banco de dados.");

    };
}