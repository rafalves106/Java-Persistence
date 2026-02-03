/**
 * @author falvesmac
 */

package br.com.falves.Terceiro_Exercicio;

import br.com.falves.sample.Produto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.ArrayList;
import java.util.List;

public class TesteConsultas {
    private final EntityManagerFactory emf = Persistence.createEntityManagerFactory("loja-ecommerce");
    private final EntityManager em = emf.createEntityManager();

    public EntityManagerFactory getEmf() {
        return emf;
    }

    public EntityManager getEm() {
        return em;
    }

    public List<Produto> pesquisarPorNome(String nome){
        System.out.println("Listando produtos " + nome + " da tabela: ");

        String jpql = "SELECT p FROM Produto p WHERE p.nome = :nome";
        var query = em.createQuery(jpql, Produto.class);
        query.setParameter("nome", nome);
        return query.getResultList();

    }

    public List<Produto> pesquisarTodosProdutos(){
        System.out.println("Listando nome dos produtos na tabela: ");

        String jpql1 = "SELECT p FROM Produto p";
        var query = em.createQuery(jpql1, Produto.class);
        return query.getResultList();
    }


    public static void main(String[] args) {
        TesteConsultas testeConsultas = new TesteConsultas();

        Produto produto = new Produto();
        produto.setNome("Xiaomi Redmi");
        produto.setPreco(1200.0);

        Produto produto1 = new Produto();
        produto1.setNome("IPhone 13 Pro");
        produto1.setPreco(3200.0);

        Produto produto2 = new Produto();
        produto2.setNome("Samsung M53");
        produto2.setPreco(1900.0);

        Produto produto3 = new Produto();
        produto3.setNome("IPhone 15 Pro Max");
        produto3.setPreco(5400.0);

        List<Produto> prods = new ArrayList<>();

        prods.add(produto);
        prods.add(produto1);
        prods.add(produto2);
        prods.add(produto3);

        testeConsultas.em.getTransaction().begin();
        prods.forEach(testeConsultas.em::persist);
        testeConsultas.em.getTransaction().commit();
        testeConsultas.em.clear();
        System.out.println("✅ Produtos salvos com sucesso no banco de dados.");

        testeConsultas.pesquisarTodosProdutos().forEach(p -> System.out.println(p.getNome()));
        testeConsultas.pesquisarPorNome("IPhone 15 Pro Max").forEach(System.out::println);

        testeConsultas.em.close();
        testeConsultas.emf.close();
    }
}