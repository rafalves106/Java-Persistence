/**
 * @author falvesmac
 */

package br.com.falves.Primeiro_Exercicio;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class TesteHibernate {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("loja-ecommerce");
        System.out.println("✅ Hibernate iniciado! Verifique se a tabela foi criada no banco.");

        entityManagerFactory.close();
    }

}