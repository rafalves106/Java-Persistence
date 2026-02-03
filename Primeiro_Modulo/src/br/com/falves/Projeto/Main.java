/**
 * @author falvesmac
 */

package br.com.falves.Projeto;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ContatoDAO contatoDAO = new ContatoDAO();
        Scanner sc = new Scanner(System.in);
        String divisor = "----------------";

        System.out.println("Bem vindo ao crud de exercício.");
        System.out.println("Irei cadastrar o seu usuário.");

        System.out.println("Digite o seu nome: ");
        String nome = sc.nextLine();

        System.out.println("Agora digite o seu email: ");
        String email = sc.nextLine();

        System.out.println("Estou salvando o seu usuário: ");
        contatoDAO.save(new Contato(1, nome, email));
        System.out.println(divisor);

        System.out.println("Listando todos os usuários cadastrados: ");
        contatoDAO.getContatos().forEach(System.out::println);
        System.out.println(divisor);

        System.out.println("Vamos atualizar o seu usuário: ");
        System.out.println("Digite um novo nome: ");
        nome = sc.nextLine();

        System.out.println("Agora digite um novo email: ");
        email = sc.nextLine();

        System.out.println("Estou alterando o seu usuário: ");
        contatoDAO.update(new Contato(1, nome, email));
        contatoDAO.getContatos().forEach(System.out::println);
        System.out.println(divisor);

        System.out.println("Estou deletando o seu usuário: ");
        contatoDAO.deleteByID(1);
    }
}